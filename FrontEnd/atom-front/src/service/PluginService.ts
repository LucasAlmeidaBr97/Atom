import getUrl, { customFetch } from "@/app/infra/Urlcontroller";
import { Plugin } from "@/types/Plugin";

const API_URL = getUrl();

function getAuthHeaders() {
  const token = localStorage.getItem("token"); 
  return {
    "Content-Type": "application/json",
    Authorization: `Bearer ${token}`,
  };
}

export async function getAllPlugins(): Promise<Plugin[]> {
  const response = await customFetch(`${API_URL}/plugin/get-all`, {
    method: "GET",
    headers: getAuthHeaders(),
  });

  if (!response.ok) {
    throw new Error("Erro ao buscar plugins.");
  }
  return response.json();
}

export async function assignPluginToUser(idUser: number, idPlugin: number) {
  const response = await customFetch(
    `${API_URL}/user-plugin/assign-user-plugin/${idUser}/${idPlugin}`,
    {
      method: "POST",
      headers: getAuthHeaders(),
    }
  );

  if (!response.ok) {
    const error = await response.text();
    throw new Error(error);
  }
}
