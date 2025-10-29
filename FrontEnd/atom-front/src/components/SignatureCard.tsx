import { TypeSignature, Signature } from "../types/Signature";
import Image from "next/image";
import AtomFalando from '../assets/atom-conversando.png';
import "./SignatureCard.scss";

interface Props {
  typeSignature: TypeSignature;
  description: string;
  price: number;
  onAction: (actionType: "adquirir" | "renovar") => void;
  isDisabled?: boolean;
  userSignature?: Signature | null;
}

export default function SignatureCard({
  typeSignature,
  // description,
  price,
  onAction,
  isDisabled = false,
  userSignature,
}: Props) {
  const isSignatureExpired = (expirationDate: string) => {
    const today = new Date();
    const expDate = new Date(expirationDate);
    return expDate < today;
  };

  const getButtonLabel = () => {
    if (!userSignature) return "Adquirir";

    if (userSignature.typeSignature === typeSignature) {
      return userSignature.status === "INACTIVE" ? "Renovar" : null;
    }

    return "Adquirir";
  };

  const shouldShowButton = () => {
    if (!userSignature) return true;

    if (userSignature.typeSignature === typeSignature) {
      return userSignature.status === "INACTIVE";
    }

    return true;
  };

  const formatDate = (dateString: string) => {
    const date = new Date(dateString);
    return date.toLocaleDateString("pt-BR");
  };

  return (
    <div className="signatureCard">
      <h3>{typeSignature === "COMMON" ? "Plano Ilimitado" : "Plano Premium"}</h3>
      <p className="price">💸 R$ {price.toFixed(2)}/mês</p>

      <Image src={AtomFalando} alt="Ícone do plano" className="signatureImage" priority  />

      <ul>
        <li>Mensagens ilimitadas</li>
        <li>24h</li>
        <li>Sem restrições de horário ou quantidade</li>
      </ul>

      {userSignature && userSignature.typeSignature === typeSignature && !isSignatureExpired(userSignature.expirationDate) ? (
        <p className="expirationDate">
          Data de expiração: {formatDate(userSignature.expirationDate)}
        </p>
      ) : (
        shouldShowButton() && getButtonLabel() && (
          <button onClick={() => onAction(getButtonLabel() === "Renovar" ? "renovar" : "adquirir")} disabled={isDisabled}>
            {getButtonLabel()}
          </button>
        )
      )}
    </div>
  );
}
