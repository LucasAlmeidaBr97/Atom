import getUrl, { customFetch } from "@/app/infra/Urlcontroller";
import { Plugin, UserPluginDTO } from "@/types/Plugin";

const baseUrl = getUrl();

export async function getAllPlugins(): Promise<Plugin[]> {
  const token = localStorage.getItem("token");
  console.log("token enviado no header:", token);
  if (!token) throw new Error("Usuário não autenticado.");
  const response = await customFetch(`${baseUrl}/plugin/get-all`, {
    method: "GET",
    headers: { 
      Authorization: `Bearer ${token}` 
    }
  });
  if (!response.ok) throw new Error("Erro ao buscar plugins.");
  return response.json();
}

export async function assignPluginToUser(idUser: number, idPlugin: number) {
  const token = localStorage.getItem("token");
  const response = await customFetch(
    `${baseUrl}/user-plugin/assign-user-plugin/${idUser}/${idPlugin}`,
    {
      method: "POST",
      headers: { Authorization: `Bearer ${token}` }
    }
  );
  if (!response.ok) throw new Error(await response.text());
}

export async function getUserPlugins(idUser: number): Promise<UserPluginDTO[]> {
  const token = localStorage.getItem("token");
  if (!token) throw new Error("Usuário não autenticado.");
  const response = await customFetch(`${baseUrl}/user-plugin/${idUser}`, {
    headers: { Authorization: `Bearer ${token}` }
  });
  if (!response.ok) throw new Error("Erro ao buscar plugins do usuário.");

  const result = (await response.json()) as UserPluginDTO[];
  return result;
}

export async function toggleUserPlugin(idPlugin: number, idUser: number) {
  const token = localStorage.getItem("token");
  if (!token) throw new Error("Usuário não autenticado.");

  const response = await customFetch(
    `${baseUrl}/user-plugin/enable/${idPlugin}/${idUser}`,
    {
      method: "PUT",
      headers: { Authorization: `Bearer ${token}` }
    }
  );

  if (!response.ok) throw new Error(await response.text());
}


