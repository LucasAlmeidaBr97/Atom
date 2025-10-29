"use client";

import { useEffect, useState } from "react";
import { toggleUserPlugin, getUserPlugins } from "@/service/PluginStore";
import { UserPluginDTO } from "@/types/Plugin";
import PluginCard from "../components/PluginCard";
import "./PluginCard.scss";
import React from "react";

export default function MyPlugin() {
  const [myPlugin, setMyPlugin] = React.useState<UserPluginDTO[]>([]);
  const [idUser, setIdUser] = useState<number | null>(null);

  useEffect(() => {
    const storedId = Number(localStorage.getItem("idUser"));
    setIdUser(storedId);
  }, []);

  useEffect(() => {
    async function loadUserPlugins() {
      try {
        const data = await getUserPlugins(idUser!);
        setMyPlugin(data);
      } catch (error) {
        console.error(error);
      }
    }

    if (idUser !== null) {
      loadUserPlugins();
    }
  }, [idUser]);

  function handleToggle(pluginId: number) {
    if (!idUser) return;

    toggleUserPlugin(pluginId, idUser)
      .then(() => getUserPlugins(idUser))
      .then((data: UserPluginDTO[]) => {
        setMyPlugin(data);
      })
      .catch((error) => {
        console.error(error);
        alert("Erro ao alterar status do plug-in.");
      });
  }

  return (
  <div className="p-4">
    <h2 className="text-2xl mb-4 font-bold">Meus Plug-ins</h2>

    {myPlugin && myPlugin.length > 0 ? (
      <div className="pluginsGrid">
        {myPlugin.map((userPlugin) => (
          <PluginCard
            key={userPlugin.plugin.id}
            plugin={userPlugin.plugin}
            onAction={handleToggle}
            actionLabel=""
            isDisabled={false}
            owned={true}
            enabled={userPlugin.enable}
            status={userPlugin.status}
            showStatus={true}
          />
        ))}
      </div>
    ) : (
      <p>Você não possui plugins</p>
    )}
  </div>
);
}
