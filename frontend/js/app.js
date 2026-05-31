// StockTools — Frontend
// Kaique: desenvolver aqui
// API base: http://localhost:8080/api
// Autenticação: Basic Auth (login:senha) no header Authorization

const API = 'http://localhost:8080/api';

async function listarFerramentas() {
  const res = await fetch(API + '/ferramentas', {
    headers: {
      Authorization: 'Basic ' + btoa('admin:admin123'),
      'Content-Type': 'application/json'
    }
  });
  if (!res.ok) throw new Error('Erro ' + res.status);
  return res.json();
}
