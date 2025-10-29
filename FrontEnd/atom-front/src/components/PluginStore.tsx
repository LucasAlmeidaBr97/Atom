import { useEffect, useState } from "react";
import { getAllPlugins, getUserPlugins, assignPluginToUser } from "@/service/PluginStore";
import { Plugin, Status } from "@/types/Plugin";
import PluginCard from "@/components/PluginCard";
import PaymentMethodSelector from "@/components/PaymentMethodSelector";
import './PluginCard.scss';

export default function PluginStore() {
  const [plugins, setPlugins] = useState<Plugin[]>([]);
  const [userPlugins, setUserPlugins] = useState<number[]>([]);
  const [selectedPlugin, setSelectedPlugin] = useState<Plugin | null>(null);
  const [showPaymentSelector, setShowPaymentSelector] = useState(false);

  const idUser = Number(localStorage.getItem("idUser"));

  useEffect(() => {
    async function loadPlugins() {
      try {
        const data = await getAllPlugins();
        setPlugins(data);
      } catch (error) {
        console.error("Erro ao carregar plugins:", error);
      }
    }

    async function loadUserPlugins() {
      try {
        const data = await getUserPlugins(idUser);
        const pluginIds = data.map(p => p.plugin.id);
        setUserPlugins(pluginIds);
      } catch (error) {
        console.error(error);
      }
    }

    loadPlugins();
    loadUserPlugins();
  }, [idUser]);

  async function confirmAcquire() {
    if (!selectedPlugin) return;
    try {
      await assignPluginToUser(idUser, selectedPlugin.id);
      alert(`Plug-in ${selectedPlugin.name} adquirido com sucesso!`);
      const data = await getUserPlugins(idUser);
      const pluginIds = data.map(p => p.plugin.id);
      setUserPlugins(pluginIds);
      setShowPaymentSelector(false);
      setSelectedPlugin(null);
    } catch (error) {
      alert(error);
    }
  }

  function handleOpenPayment(plugin: Plugin) {
    setSelectedPlugin(plugin);
    setShowPaymentSelector(true);
  }

  function handleClosePayment() {
    setShowPaymentSelector(false);
    setSelectedPlugin(null);
  }

  return (
    <div className="p-4">
      <h2 className="text-2xl mb-4 font-bold">Loja de Plug-ins</h2>
      <div className="pluginsGrid">
        {plugins.map((plugin) => (
          <PluginCard
            key={plugin.id}
            plugin={plugin}
            onAction={() => handleOpenPayment(plugin)}
            actionLabel="Adquirir"
            isDisabled={plugin.status !== Status.ACTIVE}
            owned={userPlugins.includes(plugin.id)}
            showStatus={false}
          />
        ))}
      </div>

      {showPaymentSelector && selectedPlugin && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50 p-4">
          <div className="bg-white rounded-lg p-6 max-w-md w-full max-h-full overflow-auto">
            <h3 className="text-xl font-semibold text-center mb-4">
              Forma de pagamento para <strong>{selectedPlugin.name}</strong>
            </h3>
            <PaymentMethodSelector
              pluginName={selectedPlugin.name}
              onCancel={handleClosePayment}
              onConfirm={confirmAcquire}
            />
          </div>
        </div>
      )}

    </div>
  );
}
