import { Link } from "react-router-dom";
import { useCart } from "../context/CartContext";
import "./ProductCard.css";


export default function ProductCard({ produto }) {
  const { addToCart } = useCart();

  return (
    <div className="product-card">
      <div className="product-image">
        {/* Placeholder image */}
        <img src={produto.img ?? "https://images.unsplash.com/photo-1605296867304-46d5465a13f1?auto=format&fit=crop&w=800&q=60"}
          alt={produto.nome}
          style={{ width: "100%", height: "100%", objectFit: "cover", borderRadius: 8 }} />
      </div>

      <h3 className="product-title">{produto.nome}</h3>
      <div className="product-price">R$ {(Number(produto.valor)).toFixed(2)}</div>

      <div className="card-overlay">
        <div style={{ display: "flex", gap: 8 }}>
          <Link to={`/produtos/${produto.id || produto.idProduto}`} className="view-btn">
            <span>Ver</span>
            <span className="arrow">→</span>
          </Link>

          <button className="view-btn" onClick={() => addToCart(produto)}>
            <span>Adicionar</span>
            <span className="arrow">→</span>
          </button>
        </div>
      </div>
    </div>
  );
}
