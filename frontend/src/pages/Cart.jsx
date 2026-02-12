import { useCart } from "../context/CartContext";
import { Link, useNavigate } from "react-router-dom";
import "./Cart.css";

export default function CartPage() {
  const { cart, updateQty, removeFromCart, totalValue, clear } = useCart();
  const nav = useNavigate();

  if (cart.length === 0)
    return (
      <div className="cart-empty">
        <h2>Seu carrinho está vazio 😕</h2>
        <Link to="/produtos" className="btn-view-products">
          Ver produtos
        </Link>
      </div>
    );

  return (
    <div className="cart-container">
      <h2 className="cart-title">🛒 Meu Carrinho</h2>

      <div className="cart-list">
        {cart.map((p) => (
          <div key={p.id} className="cart-item">
            <img
              src={
                p.imagem ||
                "https://images.unsplash.com/photo-1605296867304-46d5465a13f1"
              }
              alt={p.nome}
              className="cart-img"
            />

            <div className="cart-info">
              <h3>{p.nome}</h3>
              <p className="price">R$ {Number(p.valor).toFixed(2)}</p>
            </div>

            <div className="cart-controls">
              <input
                type="number"
                value={p.quantidade}
                min="1"
                onChange={(e) =>
                  updateQty(
                    p.id,
                    Math.max(1, Number(e.target.value) || 1)
                  )
                }
              />

              <p className="item-total">
                R$ {(p.quantidade * Number(p.valor)).toFixed(2)}
              </p>

              <button
                className="remove-btn"
                onClick={() => removeFromCart(p.id)}
              >
                ✖
              </button>
            </div>
          </div>
        ))}
      </div>

      <div className="cart-footer">
        <strong className="cart-total">
          Total: <span>R$ {totalValue.toFixed(2)}</span>
        </strong>

        <div className="cart-actions">
          <button className="btn-clear" onClick={clear}>
            Limpar
          </button>

          <button className="btn-checkout" onClick={() => nav("/checkout")}>
            Finalizar Compra
          </button>
        </div>
      </div>
    </div>
  );
}
