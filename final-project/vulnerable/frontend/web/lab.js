// A01 lab. The switch only chooses which API is attacked; neither API has a toggle inside.
const ATTACKER = 'http://localhost:4000';
const $ = (selector) => document.querySelector(selector);

const scenarios = {
  idor: {
    name: 'IDOR', title: 'Ver cuentas ajenas', cwe: 'CWE-639', action: 'Intentar ver la cuenta de Bruno',
    about: 'Basta cambiar el número de cuenta en la petición para ver los datos de otra persona.',
    bad: '// ownership is never checked\nreturn findById(id);',
    good: 'Account account = findById(id);\npolicy.requireOwner(account, principal);\nreturn account;',
    sonar: 'No lo detecta', principle: 'Privilegios mínimos', phase: 'Diseño y pruebas',
  },
  csrf: {
    name: 'CSRF', title: 'Transferir sin permiso', cwe: 'CWE-352', action: 'Lanzar transferencia falsa',
    about: 'Otra página mueve $100 usando la sesión que la víctima tiene abierta.',
    bad: 'http.csrf(csrf -> csrf.disable());',
    good: '// CSRF protection stays on (Spring Security default):\n// every POST requires the session token',
    sonar: 'java:S4502', principle: 'Seguridad por defecto', phase: 'Codificación',
  },
  ssrf: {
    name: 'SSRF', title: 'Entrar a la red interna', cwe: 'CWE-918', action: 'Intentar leer el secreto interno',
    about: 'La API descarga la dirección que le envíen, incluida una a la que solo llega el servidor.',
    bad: '// any address the client sends is visited\nHttpRequest.newBuilder(url)',
    good: 'URI destination = policy.requireAllowed(url);\nHttpRequest.newBuilder(destination)',
    sonar: 'No en Community Build', principle: 'Validación de datos de entrada', phase: 'Diseño y codificación',
  },
};

let tab = 'idor';
const open = { idor: true, csrf: true, ssrf: true };
const results = {};
const version = () => (open[tab] ? 'vulnerable' : 'fixed');

const SECRET = 'http://intranet:8000/admin/secrets';

let tool = 'console';
let copied = '';

// Same attacks from a separate console or from Postman, for the selected API
function repro() {
  const on = open[tab];
  const api = on ? '$VULNERABLE_API' : '$FIXED_API';
  const jar = on ? 'v.txt' : 'c.txt';
  const url = on ? '{{VULNERABLE_API}}' : '{{FIXED_API}}';
  const load = ['1. Cargar las variables (en la carpeta final-project)', 'cp -n .env.example .env\nset -a; . ./.env; set +a'];
  const login = on
    ? ['2. Iniciar sesión como Ana', 'curl -s -c v.txt -d "username=ana&password=$DEMO_PASSWORD" \\\n  $VULNERABLE_API/login']
    : ['2. Iniciar sesión como Ana (pide token CSRF)', 'token() { curl -s -b c.txt -c c.txt $FIXED_API/api/csrf \\\n  | python3 -c \'import sys,json;print(json.load(sys.stdin)["token"])\'; }\ncurl -s -b c.txt -c c.txt -H "X-CSRF-TOKEN: $(token)" \\\n  -d "username=ana&password=$DEMO_PASSWORD" $FIXED_API/login'];
  const pmEnv = ['1. Crear un Environment con las variables', 'VULNERABLE_API, FIXED_API,\nATTACKER_ORIGIN, DEMO_PASSWORD'];
  const pmLogin = on
    ? ['2. Iniciar sesión: POST · Body x-www-form-urlencoded', `POST ${url}/login\nusername = ana\npassword = {{DEMO_PASSWORD}}`]
    : ['2. Pedir el token e iniciar sesión', `GET ${url}/api/csrf        (copiar "token")\n\nPOST ${url}/login\nHeader  X-CSRF-TOKEN = <token>\nBody x-www-form-urlencoded\n  username = ana\n  password = {{DEMO_PASSWORD}}`];
  const attack = {
    idor: {
      console: ['3. Pedir la cuenta de Bruno', `curl -s -b ${jar} -w "  [%{http_code}]\\n" \\\n  ${api}/api/accounts/2`],
      postman: ['3. Pedir la cuenta de Bruno', `GET ${url}/api/accounts/2`],
      expect: on ? '200 con el dueño y el saldo de Bruno.' : '404: la API no confirma que la cuenta exista.',
    },
    csrf: {
      console: ['3. Transferir solo con la cookie, sin token CSRF', `curl -s -b ${jar} -w "  [%{http_code}]\\n" \\\n  -H "Origin: $ATTACKER_ORIGIN" \\\n  -d "to=3&amount=100" ${api}/api/transfers`],
      postman: ['3. Transferir solo con la cookie, sin token CSRF', `POST ${url}/api/transfers\nHeader  Origin = {{ATTACKER_ORIGIN}}\nBody x-www-form-urlencoded\n  to = 3\n  amount = 100`],
      expect: on ? '200: salen $100 de la cuenta de Ana. Reinicia el laboratorio para recuperar los saldos.' : '403: sin token no se mueve dinero.',
    },
    ssrf: {
      console: ['3. Pedir a la API un documento de la red interna', on
        ? `curl -s -b v.txt -w "  [%{http_code}]\\n" \\\n  --data-urlencode "url=${SECRET}" \\\n  $VULNERABLE_API/api/receipts/import`
        : `curl -s -b c.txt -c c.txt -w "  [%{http_code}]\\n" \\\n  -H "X-CSRF-TOKEN: $(token)" \\\n  --data-urlencode "url=${SECRET}" \\\n  $FIXED_API/api/receipts/import`],
      postman: ['3. Pedir a la API un documento de la red interna', `${on ? '' : `GET ${url}/api/csrf        (token nuevo tras el login)\n\n`}POST ${url}/api/receipts/import\n${on ? '' : 'Header  X-CSRF-TOKEN = <token>\n'}Body x-www-form-urlencoded\n  url = ${SECRET}`],
      expect: on ? '200 con el secreto de la intranet, a la que no se llega desde tu equipo.' : '400: el destino no está en la lista permitida.',
    },
  }[tab];
  const steps = tool === 'console' ? [load, login, attack.console] : [pmEnv, pmLogin, attack.postman];

  $('#repro-subtitle').textContent = `${tool === 'console' ? 'Consola aparte (bash y curl)' : 'Postman'} · API ${on ? 'vulnerable' : 'corregida'}. Sigue la pestaña y el interruptor de arriba.`;
  for (const button of document.querySelectorAll('#tools button')) {
    button.setAttribute('aria-pressed', String(button.dataset.tool === tool));
  }
  $('#steps').replaceChildren(...steps.map(([title, code], index) => {
    const key = tool + tab + on + index;
    const item = document.createElement('li');
    const head = document.createElement('div');
    const name = document.createElement('span');
    const copy = document.createElement('button');
    const block = document.createElement('pre');
    name.textContent = title;
    block.textContent = code;
    copy.type = 'button';
    copy.textContent = copied === key ? 'Copiado' : 'Copiar';
    copy.addEventListener('click', () => navigator.clipboard?.writeText(code).then(() => { copied = key; repro(); }));
    head.append(name, copy);
    item.append(head, block);
    return item;
  }));
  $('#expect').textContent = attack.expect;
  $('#expect-box').className = on ? 'attacked' : 'blocked';
  $('#env-hint').textContent = tool === 'console'
    ? 'La clave debe ser la misma con la que arrancaron las API. Con infisical, usa la del entorno.'
    : 'Postman guarda la cookie de sesión solo. Cada API usa un nombre de cookie distinto.';
}

function render() {
  const scenario = scenarios[tab];
  const result = results[tab];
  const count = Object.values(open).filter(Boolean).length;
  $('#count').textContent = `${count} de 3`;
  $('#score').style.background = count ? '#b42318' : '#047857';
  $('#bulk').textContent = count ? 'Proteger todo' : 'Volver a exponer';
  for (const button of document.querySelectorAll('nav button')) {
    button.setAttribute('aria-pressed', String(button.dataset.id === tab));
    button.classList.toggle('open', open[button.dataset.id]);
  }
  for (const key of ['cwe', 'title', 'about', 'sonar', 'principle', 'phase']) {
    $(`#${key}`).textContent = scenario[key];
  }
  $('#toggle').setAttribute('aria-checked', String(open[tab]));
  $('#status').textContent = open[tab] ? 'Vulnerabilidad activa' : 'Protegido';
  $('#attack').textContent = scenario.action;
  $('#code-label').textContent = open[tab] ? 'Código en ejecución · vulnerable' : 'Código en ejecución · corregido';
  $('#code').textContent = open[tab] ? scenario.bad : scenario.good;
  $('#result').className = result?.state ?? '';
  $('#verdict').textContent = result?.verdict ?? 'Listo para probar';
  $('#log').textContent = result?.log ?? 'Escribe la clave demo y pulsa el botón morado.';
  repro();
}

// The suffix makes the target visible in the Name column of the Network tab
const PORTS = { vulnerable: 8080, fixed: 8081 };
const at = (api, path) => {
  const version = api.split('/').pop();
  return `${api}${path}?api=${version}-${PORTS[version]}`;
};

// Signs in and returns the account of that user in the selected API
async function signIn(api, username) {
  const csrf = await (await fetch(at(api, '/api/csrf'))).json();
  const response = await fetch(at(api, '/login'), {
    method: 'POST',
    headers: csrf.token ? { [csrf.headerName]: csrf.token } : {},
    body: new URLSearchParams({ username, password: $('#password').value }),
  });
  if (!response.ok) throw new Error('Clave incorrecta, o usuario bloqueado durante un minuto.');
  return (await fetch(at(api, '/api/me'))).json();
}

// Ana signs in last, so the browser keeps the victim's session
async function balances(api) {
  const mallory = await signIn(api, 'mallory');
  const ana = await signIn(api, 'ana');
  $('#mallory').textContent = `$${mallory.balance.toFixed(2)}`;
  $('#ana').textContent = `$${ana.balance.toFixed(2)}`;
  return ana.balance;
}

// Runs the attack page from its own origin and waits for what it reports
function fromAttacker(target) {
  return new Promise((resolve, reject) => {
    const frame = document.createElement('iframe');
    const finish = () => {
      clearTimeout(timer);
      window.removeEventListener('message', listen);
      frame.remove();
    };
    const listen = (event) => {
      if (event.origin === ATTACKER && event.source === frame.contentWindow) {
        finish();
        resolve(event.data);
      }
    };
    const timer = setTimeout(() => {
      finish();
      reject(new Error('La página atacante no respondió.'));
    }, 8000);
    window.addEventListener('message', listen);
    frame.src = `${ATTACKER}/?target=${target}&auto=csrf`;
    document.body.append(frame);
  });
}

const attacks = {
  async idor(api) {
    await balances(api);
    const response = await fetch(at(api, '/api/accounts/2'));
    const body = await response.text();
    return {
      attacked: response.ok,
      log: `GET /api/accounts/2  →  ${response.status}\n${body}\n\n${response.ok ? 'Ana ve la cuenta de otra persona.' : 'La cuenta no es de Ana.'}`,
    };
  },
  async csrf(api, target) {
    const before = await balances(api);
    await fromAttacker(target);
    const after = await balances(api);
    return {
      attacked: after < before,
      log: `POST /api/transfers desde ${ATTACKER}\n\nSaldo de Ana: ${before.toFixed(2)} → ${after.toFixed(2)}${after < before ? '' : '\nSin token CSRF, el saldo no cambia.'}`,
    };
  },
  async ssrf(api) {
    await balances(api);
    const csrf = await (await fetch(at(api, '/api/csrf'))).json();
    const response = await fetch(at(api, '/api/receipts/import'), {
      method: 'POST',
      headers: csrf.token ? { [csrf.headerName]: csrf.token } : {},
      body: new URLSearchParams({ url: SECRET }),
    });
    const body = await response.text();
    return {
      attacked: response.ok,
      log: `POST /api/receipts/import  url=${SECRET}  →  ${response.status}\n${body}\n\n${response.ok ? 'La API leyó un secreto de la red interna.' : 'Destino no permitido.'}`,
    };
  },
};

$('nav').append(...Object.entries(scenarios).map(([id, scenario]) => {
  const button = document.createElement('button');
  button.type = 'button';
  button.dataset.id = id;
  button.textContent = scenario.name;
  button.addEventListener('click', () => { tab = id; render(); });
  return button;
}));

$('#toggle').addEventListener('click', () => {
  open[tab] = !open[tab];
  delete results[tab];
  render();
});

$('#bulk').addEventListener('click', () => {
  const expose = !Object.values(open).some(Boolean);
  for (const id of Object.keys(open)) {
    open[id] = expose;
    delete results[id];
  }
  render();
});

$('#attack').addEventListener('click', async () => {
  const id = tab;
  const target = version();
  const controls = document.querySelectorAll('button');
  controls.forEach((button) => { button.disabled = true; });
  try {
    const { attacked, log } = await attacks[id](`/lab-api/${target}`, target);
    const destination = `API ${target === 'fixed' ? 'corregida' : 'vulnerable'} · localhost:${PORTS[target]}`;
    results[id] = { state: attacked ? 'attacked' : 'blocked', verdict: attacked ? 'El ataque funcionó' : 'Ataque bloqueado', log: `${destination}\n\n${log}` };
  } catch (error) {
    results[id] = { state: '', verdict: 'No se pudo ejecutar', log: error.message };
  }
  controls.forEach((button) => { button.disabled = false; });
  render();
});

for (const button of document.querySelectorAll('#tools button')) {
  button.addEventListener('click', () => { tool = button.dataset.tool; repro(); });
}

render();
