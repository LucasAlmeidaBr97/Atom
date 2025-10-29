import getUrl, { customFetch } from "@/app/infra/Urlcontroller";

const API_URL = getUrl();

export type UserData = {
  nome: string;
  email: string;
  senha: string;
};

export async function createUser(userData: UserData) {
  try {
    const response = await customFetch(`${API_URL}/auth/signup`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(userData),
    });

    if (!response.ok) {
      const errorText = await response.text();
      throw new Error(errorText);
    }

    const result = await response.json();
    return result;

  } catch (error) {
    console.error("Erro ao criar usuário:", error);
    throw error;
  }
}
