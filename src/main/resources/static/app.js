// Simple client for the REST API
const baseUrl = window.location.origin;

function setToken(token) {
  localStorage.setItem('token', token || '');
  renderAuthState();
}

function getToken() {
  return localStorage.getItem('token') || '';
}

function clearToken() {
  localStorage.removeItem('token');
  renderAuthState();
}

async function api(path, { method = 'GET', body, auth = true } = {}) {
  const headers = { 'Content-Type': 'application/json' };
  if (auth && getToken()) {
    headers['Authorization'] = 'Bearer ' + getToken();
  }
  const res = await fetch(baseUrl + path, {
    method,
    headers,
    body: body ? JSON.stringify(body) : undefined,
  });
  const text = await res.text();
  let data;
  try { data = text ? JSON.parse(text) : {}; } catch (_) { data = text; }
  if (!res.ok) {
    throw { status: res.status, data };
  }
  return data;
}

function renderAuthState() {
  const el = document.getElementById('auth-state');
  if (!el) return;
  const t = getToken();
  // Update text
  el.textContent = t ? 'Token set (hidden). You are authenticated.' : 'No token. You are anonymous.';
  // Update Bootstrap alert styles
  el.classList.remove('alert-secondary','alert-success','alert-warning');
  el.classList.add('alert');
  if (t) {
    el.classList.add('alert-success');
  } else {
    el.classList.add('alert-warning');
  }
}

document.addEventListener('DOMContentLoaded', renderAuthState);
