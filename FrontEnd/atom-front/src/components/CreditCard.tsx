interface CreditCardProps {
  brand: string;
  cardHolder: string;
  cardNumber: string;
  expiryDate: string;
}

export default function CreditCard({ brand, cardHolder, cardNumber, expiryDate }: CreditCardProps) {
  return (
    <div style={{
      border: "1px solid #ccc",
      borderRadius: "10px",
      padding: "1rem",
      backgroundColor: "#f0f4ff",
      color: "#1e40af"
    }}>
      <h3>{brand} - Cartão de Crédito</h3>
      <p><strong>Titular:</strong> {cardHolder}</p>
      <p><strong>Número:</strong> {cardNumber}</p>
      <p><strong>Validade:</strong> {expiryDate}</p>
    </div>
  );
}
