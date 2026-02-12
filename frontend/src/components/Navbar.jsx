import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import { useCart } from "../context/CartContext";
import "./Navbar.css";

export default function Navbar() {
  const { user, logout } = useAuth();
  const { cart } = useCart();
  const nav = useNavigate();

  // Quantidade segura do carrinho (evita NaN)
  const cartCount = cart.reduce((sum, item) => sum + (item.quantidade || 0), 0);

  function handleLogout() {
    logout();
    nav("/login");
  }

  return (
    <nav className="navbar-neon">
      <div className="logo">
        <span className="logo-glow">⚡</span>
        <h2>Minha Loja</h2>
      </div>

      <div className="navbar-links">

        {/* HOME VOLTOU */}
        <Link to="/">Home</Link>

        <Link to="/produtos">Produtos</Link>
        <Link to="/sobre-nos">Sobre Nós</Link>

        {/* Carrinho sempre aparece */}
        <Link to="/carrinho" className="cart-btn">
          🛒 Carrinho ({cartCount})
        </Link>

        {/* Se não estiver logado */}
        {!user && (
          <Link to="/login" className="login-btn">
            Conectar
          </Link>
        )}

        {/* Se estiver logado */}
        {user && (
          <>
            <span className="user">
              Olá, {user.nome || user.email}
            </span>

            <button onClick={handleLogout} className="btn-logout">
              Sair
            </button>
          </>
        )}

      </div>
    </nav>
  );
}
