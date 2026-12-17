// The bank's legitimate application.
const API = 'http://localhost:8080';
const output = document.querySelector('#output');

async function call(path, options = {}) {
  const response = await fetch(API + path, { credentials: 'include', ...options });
  const text = await response.text();
  output.textContent = `${response.status} ${path}\n${text}`;
  return response.ok && text ? JSON.parse(text) : null;
}

async function refresh() {
  const account = await call('/api/me');
  if (account) {
    document.querySelector('#me').textContent = `Sesión de ${account.owner}: cuenta ${account.id}`;
    document.querySelector('#balance').textContent = `$${account.balance.toFixed(2)}`;
  }
}

function onSubmit(selector, handler) {
  const form = document.querySelector(selector);
  form.addEventListener('submit', (event) => {
    event.preventDefault();
    handler(new URLSearchParams(new FormData(form)));
  });
}

onSubmit('#login', async (data) => {
  const response = await fetch(`${API}/login`, { method: 'POST', credentials: 'include', body: data });
  if (response.ok) {
    const username = data.get('username');
    // FLAW: the only "access control" of the admin option is hiding its button in the browser
    document.querySelector('#admin').hidden = username !== 'admin';
    if (username === 'admin') {
      document.querySelector('#me').textContent = 'Sesión de admin (sin cuenta)';
      document.querySelector('#balance').textContent = '$ —';
      output.textContent = '200 Sesión iniciada';
    } else {
      await refresh();
    }
  } else {
    output.textContent = `${response.status} Usuario o clave incorrectos`;
  }
});

onSubmit('#view', (data) => call(`/api/accounts/${encodeURIComponent(data.get('id'))}`));

onSubmit('#transfer', async (data) => {
  if (await call('/api/transfers', { method: 'POST', body: data })) {
    await refresh();
  }
});

document.querySelector('#admin').addEventListener('click', () => call('/api/admin/users'));
