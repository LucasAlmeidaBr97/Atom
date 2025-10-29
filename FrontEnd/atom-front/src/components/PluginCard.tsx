import Image from "next/image";
import { Plugin, Status } from "../types/Plugin";
// import AtomFalando from '../assets/atom-conversando.png';
import "./PluginCard.scss";



interface Props {
  plugin: Plugin;
  enabled?: boolean;
  status?: Status;
  onAction: (idPlugin: number) => void;
  actionLabel: string;
  isDisabled?: boolean;
  owned?: boolean;
  showStatus?: boolean;
}



export default function PluginCard({
  plugin,
  enabled = false,
  status = Status.INACTIVE,
  onAction,
  actionLabel,
  isDisabled,
  owned,
  showStatus = false,
}: Props) {
  return (
    <div className="pluginCard">
      <h3>{plugin.name}</h3>
      <p>Preço: R$ {plugin.price.toFixed(2)}</p>
      <p>{plugin.commandActivate}</p>
      <Image
        src={plugin.localImage || "/assets/atom-conversando.png"}
        alt={`Imagem do plugin ${plugin.name}`}
        width={160}
        height={160}
        className="pluginImage"
        priority
      />

      {owned ? (
        <>
          {showStatus ? (
            <>
              {status == Status.ACTIVE ? (
                <>
                  <p>Status: {enabled ? "Ativado" : "Desativado"}</p>
                  <button
                    onClick={() => onAction(plugin.id)}
                    disabled={isDisabled}
                  >
                    {enabled ? "Desativar" : "Ativar"}
                  </button>
                </>
              ) : (
                <>
                  <p>Plugin inativo. Por favor, renove sua assinatura ou entre em contato com o suporte para maiores informações.</p>
                </>
              )}
            </>
          ) : (
            <p className="ownedLabel">Já adquirido</p>
          )}
        </>
      ) : (
        <button onClick={() => onAction(plugin.id)} disabled={isDisabled}>
          {actionLabel}
        </button>
      )}
    </div>
  );
}
