interface BoletoCardProps {
  receiverName: string;
  barcode: string;
  dueDate: string;
  description: string;
}

export default function BoletoCard({ receiverName, barcode, dueDate, description }: BoletoCardProps) {
  return (
    <div style={{
      border: "1px solid #ccc",
      borderRadius: "10px",
      padding: "1rem",
      backgroundColor: "#fff7e6",
      color: "#b36b00"
    }}>
      <h3>Boleto - {receiverName}</h3>
      <p><strong>Código de barras:</strong> {barcode}</p>
      <p><strong>Vencimento:</strong> {dueDate}</p>
      <p>{description}</p>
    </div>
  );
}
