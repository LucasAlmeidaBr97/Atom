'use client';

import React from "react";
import service from "@/service";
import { useRouter } from "next/navigation";

interface IAuthProvider {
  children: React.ReactNode;
}

interface IAuthContext {
  setEmail: React.Dispatch<React.SetStateAction<string>>;
  setPassword: React.Dispatch<React.SetStateAction<string>>;
  handleLogin: () => Promise<void>;
  handleLogout: () => void;
  token: string | null;
  isAuthenticated: boolean;

}

const AuthContext = React.createContext<IAuthContext>({} as IAuthContext);

function AuthProvider({ children }: IAuthProvider) {
  const [email, setEmail] = React.useState<string>('');
  const [password, setPassword] = React.useState<string>('');
  const [token, setToken] = React.useState<string | null>(null);
  const router = useRouter();
  const [loading, setLoading] = React.useState(true);


  React.useEffect(() => {
    const storedToken = localStorage.getItem("token");
    if (storedToken) {
      setToken(storedToken);
    }
    setLoading(false);
  }, []);
  

  const handleLogin = React.useCallback(async () => {
    const response = await service.post.login({
      email,
      senha: password
    });

    if (response.ok) {
      const data = await response.json();
      setToken(data.token);
      localStorage.setItem("token", data.token);
      localStorage.setItem("idUser", data.id.toString());
      localStorage.setItem("email", email);
      router.replace('/chat');
    } else {
      const errorData = await response.json();
      alert(errorData.message || "Erro ao fazer login.");
    }

  }, [email, password, router]);

  const handleLogout = React.useCallback(() => {
    setToken(null);
    localStorage.removeItem("token");
    localStorage.removeItem("idUser");
    localStorage.removeItem("email");
    router.replace("/");
  }, [router]);

  const isAuthenticated = !!token;

  const value = React.useMemo<IAuthContext>(() => ({
    setEmail,
    setPassword,
    handleLogin,
    handleLogout,
    token,
    isAuthenticated,
    loading, 
  }), [setEmail, setPassword, handleLogin, handleLogout, token, isAuthenticated, loading]);

  

  return (
    <AuthContext.Provider value={value}>
      {children}
    </AuthContext.Provider>
  );
}

export default AuthProvider;
export { AuthContext };
