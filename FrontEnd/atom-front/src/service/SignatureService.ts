import getUrl, { customFetch } from "@/app/infra/Urlcontroller";


const API_URL = getUrl()+"/signature";

export type TypeSignature = "COMMON" | "PREMIUM";

export async function getUserSignature(emailUser: string) {
  const token = localStorage.getItem("token");
  if (!token) throw new Error("Usuário não autenticado.");

  try {
    const response = await customFetch(`${API_URL}/get-signature/${emailUser}`, {
      method: "GET",
      headers: {
        Authorization: `Bearer ${token}`,
        'Content-Type': 'application/json',
      }
    });

    if (!response.ok) {
      const errorText = await response.text();
      throw new Error(errorText);
    }

    return await response.json();
  } catch (error) {
    console.error("Erro ao buscar assinatura do usuário:", error);
    throw error;
  }
}




export async function createNewSubscription(emailUser: string, typeSignature: TypeSignature) {
  const token = localStorage.getItem("token");
  if (!token) throw new Error("Usuário não autenticado.");

  try {
    const response = await customFetch(`${API_URL}/subscribe/${emailUser}/${typeSignature}`, {

      method: "POST",
      headers: {
        Authorization: `Bearer ${token}`,
        'Content-Type': 'application/json',
      }
    });

    if (!response.ok) {
      const errorText = await response.text();
      throw new Error(errorText);
    }

    return await response.json();
  } catch (error) {
    console.error("Erro ao criar assinatura:", error);
    throw error;
  }
}

export async function updateSignatureType(emailUser: string, typeSignature: TypeSignature) {
  const token = localStorage.getItem("token");
  if (!token) throw new Error("Usuário não autenticado.");
  try {
    const response = await customFetch(`${API_URL}/update-type/${emailUser}/${typeSignature}`, {
      method: "PUT",
      headers: {
        Authorization: `Bearer ${token}`,
        'Content-Type': 'application/json',
      }
    });

    if (!response.ok) {
      const errorText = await response.text();
      throw new Error(errorText);
    }

    return await response.json();
  } catch (error) {
    console.error("Erro ao atualizar tipo de assinatura:", error);
    throw error;
  }
}

export async function isValidSignature(emailUser: string) {
  const token = localStorage.getItem("token");
  if (!token) throw new Error("Usuário não autenticado.");
  try {
    const response = await customFetch(`${API_URL}/valid-signature/${emailUser}`, {
      method: "GET",
      headers: {
        Authorization: `Bearer ${token}`,
        'Content-Type': 'application/json',
      }
    });

    if (!response.ok) {
      const errorText = await response.text();
      throw new Error(errorText);
    }

    return await response.json();
  } catch (error) {
    console.error("Erro ao validar assinatura:", error);
    throw error;
  }
}

export async function renewSignatureExpirationDate(emailUser: string) {
  const token = localStorage.getItem("token");
  if (!token) throw new Error("Usuário não autenticado.");
  try {
    const response = await customFetch(`${API_URL}/renew-signature/${emailUser}`, {
      method: "PUT",
      headers: {
        Authorization: `Bearer ${token}`,
        'Content-Type': 'application/json',
      }
    });

    if (!response.ok) {
      const errorText = await response.text();
      throw new Error(errorText);
    }

    return await response.json();
  } catch (error) {
    console.error("Erro ao renovar assinatura:", error);
    throw error;
  }




}
