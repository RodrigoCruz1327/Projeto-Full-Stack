import { useCart } from "../context/CartContext";
import { useNavigate } from "react-router-dom";
import { useState } from "react";
import PixModal from "../components/PixModal";

import "./Checkout.css";

export default function Checkout() {
  const { cart, totalValue } = useCart();
  const nav = useNavigate();

  const [loading, setLoading] = useState(false);
  const [metodo, setMetodo] = useState("cartao");

  // PIX modal
  const [pixModal, setPixModal] = useState(false);
  const [qrCodeBase64, setQrCodeBase64] = useState(null);
  const [copiaCola, setCopiaCola] = useState("");

  async function pagar(e) {
    e.preventDefault();
    setLoading(true);

    try {
      if (!cart.length) {
        alert("Seu carrinho está vazio.");
        setLoading(false);
        return;
      }

      const produtos = cart.map((item) => ({
        titulo: item.nome,
        quantidade: Number(item.quantidade),
        preco: Number(item.valor),
      }));

      const resp = await fetch("http://localhost:8080/pagamentos/create-preference", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ produtos, metodo }),
      });

      if (!resp.ok) {
        throw new Error("Erro de comunicação com o servidor.");
      }

      const data = await resp.json();

      // ---- PIX ----
      if (metodo === "pix") {
        if (!data.qr_code_base64 || !data.qr_code) {
          alert("Erro: QR Code do PIX não recebido.");
          setLoading(false);
          return;
        }

        setQrCodeBase64(data.qr_code_base64);
        setCopiaCola(data.qr_code);
        setPixModal(true);
        setLoading(false);
        return;
      }

      // ---- CARTÃO / BOLETO ----
      if (data.init_point) {
        window.location.href = data.init_point;
      } else {
        alert("Erro: URL de pagamento não recebida.");
      }

    } catch (err) {
      console.error(err);
      alert("Erro ao processar pagamento. Tente novamente.");
    } finally {
      setLoading(false);
    }
  }

  return (
    <>
      {pixModal && (
        <PixModal
          qrCodeBase64={qrCodeBase64}
          copiaCola={copiaCola}
          onClose={() => setPixModal(false)}
        />
      )}

      <div className="checkout-container">
        <h2 className="checkout-title">Finalizar Compra</h2>

        <div className="checkout-grid">
          {/* FORM */}
          <form onSubmit={pagar} className="checkout-form">
            <h3 className="checkout-subtitle">Dados do comprador</h3>

            <input placeholder="Nome completo" required className="input" />
            <input placeholder="CEP" required className="input" />
            <input placeholder="Endereço completo" required className="input" />

            <h3 className="checkout-subtitle">Método de Pagamento</h3>

            <label className="radioLabel">
              <input
                type="radio"
                name="pay"
                value="cartao"
                checked={metodo === "cartao"}
                onChange={() => setMetodo("cartao")}
              />
              Cartão de Crédito
            </label>

            <label className="radioLabel">
              <input
                type="radio"
                name="pay"
                value="pix"
                checked={metodo === "pix"}
                onChange={() => setMetodo("pix")}
              />
              PIX
            </label>

            {/* Campos do cartão */}
            {metodo === "cartao" && (
              <div className="card-section">
                <input
                  placeholder="Número do cartão"
                  required
                  className="input"
                  maxLength={19}
                />

                <input
                  placeholder="Nome do titular (como no cartão)"
                  required
                  className="input"
                />

                <input
                  placeholder="CPF do titular"
                  required
                  className="input"
                  maxLength={14}
                />

                <div className="row">
                  <input
                    placeholder="Validade (MM/AA)"
                    required
                    className="input"
                  />
                  <input
                    placeholder="CVV"
                    required
                    className="input small"
                    maxLength={4}
                  />
                </div>
              </div>
            )}

            {/* PIX */}
            {metodo === "pix" && (
              <div className="pix-box">
                O QR Code será gerado após confirmar o pagamento 💚
              </div>
            )}

            <button className="pay-btn" type="submit" disabled={loading}>
              {loading
                ? "Processando..."
                : `Finalizar (R$ ${Number(totalValue || 0).toFixed(2)})`}
            </button>
          </form>

          {/* RESUMO */}
          <aside className="checkout-summary">
            <h3>Resumo do Pedido</h3>

            {cart.map((i) => {
              const qty = Number(i.quantidade || 0);
              const unit = Number(i.valor || 0);
              const itemTotal = qty * unit;

              return (
                <div key={i.id} className="summary-item">
                  <div>
                    {i.nome} x{qty}
                  </div>
                  <div>R$ {itemTotal.toFixed(2)}</div>
                </div>
              );
            })}

            <hr className="divider" />

            <div className="summary-total">
              Total
              <div>R$ {Number(totalValue || 0).toFixed(2)}</div>
            </div>
          </aside>
        </div>
      </div>
    </>
  );
}
