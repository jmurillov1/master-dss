// The bank's legitimate application.
const API = 'http://localhost:8080';
const $ = (selector) => document.querySelector(selector);
const money = (value) => `$${value.toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })}`;
const capitalize = (text) => text.charAt(0).toUpperCase() + text.slice(1);

let account = null; // null for the administrator, who has no account
let hidden = false;
let recipient = null;

// Every answer is shown in the panel, so the demo can see what the API really returns
async function call(path, options = {}) {
  const response = await fetch(API + path, { credentials: 'include', ...options });
  const text = await response.text();
  $('#output').textContent = `${response.status} ${path}\n${text}`;
  return response.ok && text ? JSON.parse(text) : null;
}

function render() {
  const show = (value) => (hidden ? '••••••' : money(value));
  $('#total').textContent = account ? show(account.balance) : '—';
  $('#card-balance').textContent = account ? show(account.balance) : '';
  $('#card-number').textContent = account ? `Cuenta N.º ${account.id}` : '';
  $('#account-card').hidden = !account;
  $('#send').hidden = !account;
}

function showBank(username) {
  const name = capitalize(username);
  $('#name').textContent = name;
  $('#initials').textContent = name.slice(0, 2).toUpperCase();
  $('#username').textContent = `Usuario: ${username}`;
  $('#greeting').textContent = account ? `Hola, ${name}. Tu saldo disponible` : `Hola, ${name}. No tienes cuentas`;
  // FLAW: the only "access control" of the admin option is hiding its button in the browser
  $('#admin').hidden = username !== 'admin';
  $('#access').hidden = true;
  $('#bank').hidden = false;
  render();
}

async function refresh() {
  account = await call('/api/me');
  render();
}

$('#login').addEventListener('submit', async (event) => {
  event.preventDefault();
  const data = new URLSearchParams(new FormData(event.target));
  const response = await fetch(`${API}/login`, { method: 'POST', credentials: 'include', body: data });
  if (!response.ok) {
    $('#login-error').textContent = 'Usuario o contraseña incorrectos.';
    return;
  }
  const username = data.get('username');
  account = username === 'admin' ? null : await call('/api/me');
  if (username === 'admin') {
    $('#output').textContent = '200 Sesión iniciada';
  }
  event.target.reset();
  $('#login-error').textContent = '';
  showBank(username);
});

$('#menu-button').addEventListener('click', () => {
  $('#menu').hidden = !$('#menu').hidden;
  $('#menu-button').setAttribute('aria-expanded', String(!$('#menu').hidden));
});

$('#logout').addEventListener('click', async () => {
  await fetch(`${API}/logout`, { method: 'POST', credentials: 'include' });
  location.reload();
});

$('#hide').addEventListener('click', () => {
  hidden = !hidden;
  $('#hide').textContent = hidden ? 'Mostrar saldos' : 'Ocultar saldos';
  $('#hide').setAttribute('aria-pressed', String(hidden));
  render();
});

$('#view').addEventListener('submit', (event) => {
  event.preventDefault();
  call(`/api/accounts/${encodeURIComponent(new FormData(event.target).get('id'))}`);
});

$('#admin').addEventListener('click', () => call('/api/admin/users'));

// Send money: search, amount, confirmation
function step(name) {
  for (const id of ['search', 'amount', 'confirm', 'done']) {
    $(`#step-${id}`).hidden = id !== name;
  }
}

async function search() {
  const query = $('#query').value.trim().toLowerCase();
  const found = (await call(`/api/recipients?q=${encodeURIComponent(query)}`)) ?? [];
  if (query !== $('#query').value.trim().toLowerCase()) {
    return; // a newer search is on its way
  }
  // The screen masks the private data, but the API response carries all of it
  const people = found.map((row) => ({ id: row.ID, owner: row.OWNER, number: row.NUMBER, nationalId: row.NATIONAL_ID }))
    .filter((person) => person.id !== account.id);
  $('#people').replaceChildren(...people.map((person) => {
    const button = document.createElement('button');
    button.type = 'button';
    button.className = 'person';
    const avatar = document.createElement('span');
    avatar.className = 'avatar';
    avatar.textContent = person.owner.slice(0, 2).toUpperCase();
    const label = document.createElement('span');
    label.textContent = capitalize(person.owner);
    const detail = document.createElement('small');
    detail.textContent = `Cuenta •••• ${person.number.slice(-4)} · CI ••••••${person.nationalId.slice(-4)}`;
    label.append(detail);
    button.append(avatar, label);
    button.addEventListener('click', () => {
      recipient = person;
      $('#recipient').textContent = `Para ${capitalize(person.owner)} · •••• ${person.number.slice(-4)}`;
      $('#available').textContent = `Desde Ahorros · disponible ${money(account.balance)}`;
      $('#amount').value = '';
      $('#amount-error').textContent = '';
      step('amount');
    });
    return button;
  }));
  if (!people.length) {
    $('#people').textContent = 'No encontramos a esa persona.';
  }
}

$('#send').addEventListener('click', () => {
  $('#query').value = '';
  $('#people').replaceChildren();
  step('search');
  $('#transfer').showModal();
  search();
});

$('#query').addEventListener('input', search);

$('#step-amount').addEventListener('submit', (event) => {
  event.preventDefault();
  const amount = Number($('#amount').value);
  if (!(amount > 0)) {
    $('#amount-error').textContent = 'Escribe un monto mayor que cero.';
  } else if (amount > account.balance) {
    $('#amount-error').textContent = 'Saldo insuficiente.';
  } else {
    $('#confirm-amount').textContent = money(amount);
    $('#confirm-to').textContent = `a ${capitalize(recipient.owner)} desde Ahorros`;
    step('confirm');
  }
});

$('#confirm').addEventListener('click', async () => {
  const body = new URLSearchParams({ to: recipient.id, amount: $('#amount').value });
  if (await call('/api/transfers', { method: 'POST', body })) {
    $('#done-detail').textContent = `${$('#confirm-amount').textContent} a ${capitalize(recipient.owner)}`;
    step('done');
    await refresh();
  } else {
    step('amount');
    $('#amount-error').textContent = 'No se pudo enviar el dinero.';
  }
});

$('#close').addEventListener('click', () => $('#transfer').close());
$('#done').addEventListener('click', () => $('#transfer').close());

// A reload keeps the session, so the panel comes back without signing in again
call('/api/me').then((current) => {
  if (current) {
    account = current;
    showBank(current.owner);
  } else {
    $('#output').textContent = '';
  }
});
