// Shared UI helpers for Online Library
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
  if (auth && getToken()) headers['Authorization'] = 'Bearer ' + getToken();
  const res = await fetch(baseUrl + path, { method, headers, body: body ? JSON.stringify(body) : undefined });
  const text = await res.text();
  let data; try { data = text ? JSON.parse(text) : {}; } catch (_) { data = text; }
  if (!res.ok) throw { status: res.status, data };
  return data;
}

function renderAuthState() {
  const el = document.getElementById('auth-state');
  const t = getToken();
  if (el) {
    el.textContent = t ? 'Token set. You are authenticated.' : 'No token. You are anonymous.';
    el.classList.remove('alert-secondary','alert-success','alert-warning');
    el.classList.add('alert');
    el.classList.add(t ? 'alert-success' : 'alert-warning');
  }
  const navBadge = document.getElementById('nav-auth-state');
  if (navBadge) {
    navBadge.textContent = getToken() ? 'Auth: ON' : 'Auth: OFF';
    navBadge.className = 'badge ' + (getToken() ? 'bg-success' : 'bg-secondary');
  }
}

document.addEventListener('DOMContentLoaded', renderAuthState);
