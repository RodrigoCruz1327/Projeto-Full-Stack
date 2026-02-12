import { useEffect, useState } from "react";
import ProductCard from "../components/ProductCard";
import axios from "axios";
import "./Produtos.css";

export default function Produtos() {
  const [produtos, setProdutos] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const token = localStorage.getItem("token");

    if (!token) {
      alert("Você precisa estar logado!");
      return;
    }

    axios.get("http://localhost:8080/api/v1/produtos", {
      headers: { Authorization: `Bearer ${token}` }
    })
    .then(res => setProdutos(res.data))
    .catch(err => {
      console.error(err);
      alert("Erro ao carregar produtos. Verifique seu login.");
    })
    .finally(() => setLoading(false));
  }, []);

  return (
    <div className="produtos-page">
      <div className="animated-bg"></div>

      <section className="produtos-header">
        <h1>🛒 Nossos Produtos</h1>
        <p>Os melhores suplementos e itens esportivos para turbinar sua performance.</p>
      </section>

      {loading ? (
        <p className="loading">Carregando...</p>
      ) : (
        <div className="products-grid">
          {produtos.map(p => (
            <ProductCard key={p.idProduto || p.id} produto={p} />
          ))}
        </div>
      )}
    </div>
  );
}
