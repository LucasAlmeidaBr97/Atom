import Image from "next/image";

interface PixCardProps {
  receiverName?: string;
  pixKey?: string;
  qrCodeUrl: string;
  description?: string;
}

export default function PixCard({ receiverName, pixKey, qrCodeUrl, description }: PixCardProps) {
  return (
    <div>

      <Image src={qrCodeUrl} alt="QR Code Pix" width={150} height={150} />
      

      {receiverName && <p>Recebedor: {receiverName}</p>}
      {pixKey && <p>Chave Pix: {pixKey}</p>}
      {description && <p>{description}</p>}
    </div>
  );
}
