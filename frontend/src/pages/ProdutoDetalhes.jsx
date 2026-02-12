import { useParams, useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";
import axios from "axios";
import { useCart } from "../context/CartContext";
import "./ProdutoDetalhes.css";

export default function ProdutoDetalhes() {
  const { id } = useParams();
  const [produto, setProduto] = useState(null);
  const nav = useNavigate();
  const { addToCart } = useCart();

  useEffect(() => {
    axios
      .get(`http://localhost:8080/api/v1/produtos/${id}`)
      .then((res) => setProduto(res.data))
      .catch((err) => console.error(err));
  }, [id]);

  if (!produto)
    return (
      <div className="detalhes-loading">
        <p>Carregando...</p>
      </div>
    );

  const img = produto.img || produto.imagem;

  return (
    <div className="produto-detalhes-container">
      
      {/* --- botão voltar --- */}
      <button className="btn-voltar" onClick={() => nav(-1)}>
        ← Voltar
      </button>

      <div className="produto-grid">
        {/* Imagem esquerda */}
        <div className="produto-img-wrapper">
          <img
            src={
              img ||
              "https://images.unsplash.com/photo-1605296867304-46d5465a13f1"
            }
            alt={produto.nome}
            className="produto-img"
          />
        </div>

        {/* Painel da direita */}
        <aside className="produto-info-card">
          <h2 className="produto-preco">
            R$ {(Number(produto.valor ?? produto.preco)).toFixed(2)}
          </h2>

          <button className="btn-add" onClick={() => addToCart(produto)}>
            Adicionar ao carrinho
          </button>

          <button className="btn-finalizar" onClick={() => nav("/checkout")}>
            Finalizar compra
          </button>
        </aside>
      </div>

      {/* Nome + descrição */}
      <h1 className="produto-nome">{produto.nome}</h1>
      <p className="produto-desc">
        Aqui vai a descrição do produto.
      </p>
    </div>
  );
}
