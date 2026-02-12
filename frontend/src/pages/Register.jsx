import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { api } from "../api/api";
import "./Register.css";

export default function Register() {
  const [nome, setNome] = useState("");
  const [nascimento, setNascimento] = useState("");
  const [email, setEmail] = useState("");
  const [senha, setSenha] = useState("");
  const [error, setError] = useState("");

  const nav = useNavigate();

  async function criarConta(e) {
    e.preventDefault();
    setError("");

    try {
      await api.post("/api/v1/auth/register", {
        nome,
        nascimento,
        email,
        senha,
      });

      alert("Conta criada com sucesso!");
      nav("/login");

    } catch (err) {
      console.error(err);
      setError(err.response?.data?.message || "Erro ao criar conta");
    }
  }

  return (
    <div className="auth-wrapper">
      <div className="auth-card animate">
        <h2>Criar Conta</h2>
        <p className="subtitle">Preencha seus dados para continuar</p>

        <form onSubmit={criarConta} className="auth-form">
          <div className="input-group">
            <input required value={nome}
              onChange={(e) => setNome(e.target.value)} />
            <label>Nome completo</label>
          </div>

          <div className="input-group">
            <input type="date" required value={nascimento}
              onChange={(e) => setNascimento(e.target.value)} />
            <label>Data de nascimento</label>
          </div>

          <div className="input-group">
            <input type="email" required value={email}
              onChange={(e) => setEmail(e.target.value)} />
            <label>Email</label>
          </div>

          <div className="input-group">
            <input type="password" required value={senha}
              onChange={(e) => setSenha(e.target.value)} />
            <label>Senha</label>
          </div>

          <button className="auth-btn">Criar conta</button>
          {error && <p className="error">{error}</p>}

          <p className="switch">
            Já tem conta? <a href="/login">Entrar</a>
          </p>
        </form>
      </div>
    </div>
  );
}
