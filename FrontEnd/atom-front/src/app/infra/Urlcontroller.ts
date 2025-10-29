export default function getUrl(): string{
    // return "https://localhost:8080";
    // return "https://busy-cricket-usable.ngrok-free.app";
    return "https://0874-2804-7f0-d895-12e0-9c19-156e-13d3-30a4.ngrok-free.app";
}

export async function customFetch(input: RequestInfo, init: RequestInit = {}) {
  const token = localStorage.getItem("token");

  const headers = {
    ...(init.headers || {}),
    Authorization: token ? `Bearer ${token}` : "",
    "ngrok-skip-browser-warning": "true",
  };

  const response = await fetch(input, {
    ...init,
    headers,
  });

  return response;
}