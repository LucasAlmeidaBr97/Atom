import { useState } from "react";
import Image from "next/image";
import QRCode from '../assets/g5oJ1X.png'; 

interface Props {
  pluginName: string;
  onCancel: () => void;
  onConfirm: () => void;
}

export default function PaymentMethodSelector({ pluginName, onCancel, onConfirm }: Props) {
  const [selectedMethod, setSelectedMethod] = useState<"card" | "pix" | "boleto">("card");

  return (
    <div
      style={{
        position: "fixed",
        inset: 0,
        backgroundColor: "rgba(0, 0, 0, 0.5)",
        display: "flex",
        justifyContent: "center",
        alignItems: "center",
        zIndex: 1000,
      }}
    >
      <div
        style={{
          backgroundColor: "white",
          padding: "2rem",
          borderRadius: "8px",
          minWidth: "350px",
          maxWidth: "90vw",
          boxShadow: "0 4px 10px rgba(0,0,0,0.3)",
        }}
      >
        <h3 style={{ marginBottom: "1rem" }}>
          Forma de pagamento para <strong>{pluginName}</strong>
        </h3>

        <div style={{ display: "flex", gap: "0.5rem", marginBottom: "1rem" }}>
          <button
            onClick={() => setSelectedMethod("card")}
            style={{
              flex: 1,
              padding: "0.5rem",
              backgroundColor: selectedMethod === "card" ? "#1e40af" : "#eee",
              color: selectedMethod === "card" ? "white" : "black",
              border: "none",
              borderRadius: "4px",
              cursor: "pointer",
            }}
          >
            Cartão
          </button>
          <button
            onClick={() => setSelectedMethod("pix")}
            style={{
              flex: 1,
              padding: "0.5rem",
              backgroundColor: selectedMethod === "pix" ? "#1e40af" : "#eee",
              color: selectedMethod === "pix" ? "white" : "black",
              border: "none",
              borderRadius: "4px",
              cursor: "pointer",
            }}
          >
            Pix
          </button>
          <button
            onClick={() => setSelectedMethod("boleto")}
            style={{
              flex: 1,
              padding: "0.5rem",
              backgroundColor: selectedMethod === "boleto" ? "#1e40af" : "#eee",
              color: selectedMethod === "boleto" ? "white" : "black",
              border: "none",
              borderRadius: "4px",
              cursor: "pointer",
            }}
          >
            Boleto
          </button>
        </div>

    
        <div style={{ minHeight: "180px", marginBottom: "1rem" }}>
          {selectedMethod === "card" && (
            <form style={{ display: "flex", flexDirection: "column", gap: "0.5rem" }}>
              <input type="text" placeholder="Nome no cartão" />
              <input type="text" placeholder="Número do cartão" />
              <div style={{ display: "flex", gap: "0.5rem" }}>
                <input type="text" placeholder="Validade (MM/AA)" style={{ flex: 1 }} />
                <input type="text" placeholder="CVV" style={{ flex: 1 }} />
              </div>
            </form>
          )}

          {selectedMethod === "pix" && (
            <div style={{ textAlign: "center" }}>
              <Image src={QRCode} alt="QR Code Pix" width={150} height={150} />

              <p>Chave Pix: <strong>atom@pagamentos.com</strong></p>
            </div>
          )}

          {selectedMethod === "boleto" && (
            <div>
              <p>Use o código abaixo para pagamento:</p>
              <div
                style={{
                  backgroundColor: "#eee",
                  padding: "0.5rem",
                  borderRadius: "4px",
                  fontFamily: "monospace",
                  marginBottom: "0.5rem",
                }}
              >
                34191.79001 01043.510047 91020.150008 1 94760000010000
              </div>
              <p style={{ fontSize: "0.9rem" }}>
                O boleto expira em 2 dias úteis. Após o pagamento, a confirmação pode levar até 24h.
              </p>
            </div>
          )}
        </div>

        {/* Botões de ação */}
        <div style={{ display: "flex", justifyContent: "flex-end", gap: "0.5rem" }}>
          <button
            onClick={onCancel}
            style={{
              padding: "0.5rem 1rem",
              backgroundColor: "#ccc",
              border: "none",
              borderRadius: "4px",
              cursor: "pointer",
            }}
          >
            Cancelar
          </button>
          <button
            onClick={onConfirm}
            style={{
              padding: "0.5rem 1rem",
              backgroundColor: "#1e40af",
              color: "white",
              border: "none",
              borderRadius: "4px",
              cursor: "pointer",
            }}
          >
            Confirmar pagamento
          </button>
        </div>
      </div>
    </div>
  );
}
