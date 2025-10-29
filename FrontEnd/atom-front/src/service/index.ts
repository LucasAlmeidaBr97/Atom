import getUrl, { customFetch } from "@/app/infra/Urlcontroller";

const API_URL = getUrl();

const service = {
  post: {
    async login(req: { email: string; senha: string }) {
      localStorage.removeItem("token");
      const response = await customFetch(`${API_URL}/auth/login`, {
        method: 'POST',
        headers: {
          Accept: 'application/json, text/plain, */*',
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(req),
      });

      return response;
    },
     async chat(req: { mensagem: string }, token: string) {
      const response = await customFetch(`${API_URL}/chat`, {
        method: 'POST',
        headers: {
          Accept: 'application/json, text/plain, */*',
          'Content-Type': 'application/json',
          Authorization: `Bearer ${token}`
        },
        body: JSON.stringify(req),
      });

      return response;
    }
  },
};

export default service;
