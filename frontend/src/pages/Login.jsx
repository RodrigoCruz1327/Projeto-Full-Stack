import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { api } from "../api/api";
import { useAuth } from "../context/AuthContext"; // ← IMPORTANTE
import "./Login.css";

export default function Login() {
  const [email, setEmail] = useState("");
  const [senha, setSenha] = useState("");
  const [error, setError] = useState("");
  const nav = useNavigate();

  const { login } = useAuth(); // ← PEGAR FUNÇÃO DO CONTEXTO

  async function submit(e) {
    e.preventDefault();
    setError("");

    try {
      const res = await api.post("/api/v1/auth/login", { email, senha });

      const token = res.data.token;
      const usuario = res.data;

      // 🔥 SALVA NO CONTEXTO (ATUALIZA NAVBAR NA HORA)
      login(usuario, token);

      nav("/produtos");

    } catch (err) {
      console.error(err);
      setError(err.response?.data?.message || "Servidor indisponível");
    }
  }

  return (
    <div className="auth-wrapper">
      <div className="auth-card animate">
        <h2>Bem-vindo(a)</h2>
        <p className="subtitle">Entre para acessar sua conta</p>

        <form onSubmit={submit} className="auth-form">
          <div className="input-group">
            <input 
              type="email" 
              required 
              value={email}
              onChange={(e) => setEmail(e.target.value)} 
            />
            <label>Email</label>
          </div>

          <div className="input-group">
            <input 
              type="password" 
              required 
              value={senha}
              onChange={(e) => setSenha(e.target.value)} 
            />
            <label>Senha</label>
          </div>

          <button className="auth-btn">Entrar</button>
          {error && <p className="error">{error}</p>}

          <p className="switch">
            Ainda não tem conta? <a href="/register">Criar conta</a>
          </p>
        </form>
      </div>
    </div>
  );
}
