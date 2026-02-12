import "./PixModal.css";

export default function PixModal({ qrCode, copiaCola, onClose }) {
  return (
    <div className="pix-overlay">
      <div className="pix-modal">
        <h2 className="pix-title">Pagamento via PIX</h2>

        <img
          src={`data:image/png;base64,${qrCode}`}
          alt="QR Code"
          className="pix-qrcode"
        />

        <p className="pix-instruction">Escaneie o QR Code ou copie abaixo:</p>

        <textarea className="pix-textarea" readOnly value={copiaCola} />

        <button
          className="pix-copy-btn"
          onClick={() => navigator.clipboard.writeText(copiaCola)}
        >
          Copiar Código PIX
        </button>

        <button className="pix-close-btn" onClick={onClose}>
          Fechar
        </button>
      </div>
    </div>
  );
}
