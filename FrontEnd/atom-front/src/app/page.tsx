'use client';

import { AuthContext } from "@/context/auth";
import React, { useEffect } from "react";
import './page.scss';
import Image from "next/image";
import logo from '../assets/logo.png';
import { useRouter } from 'next/navigation';

export default function Home() {
  const { setEmail, setPassword, handleLogin } = React.useContext(AuthContext);
  const router = useRouter();
  const { token } = React.useContext(AuthContext);

  useEffect(() => {
    if (token) {
      router.replace("/chat");
    }
  }, [token, router]);

  const handleChange = React.useCallback((event: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = event.target;

    const fieldSetters = {
      email: setEmail,
      senha: setPassword,
    };

    fieldSetters[name as keyof typeof fieldSetters](value);
  }, [setEmail, setPassword]);

  const handleSubmit = React.useCallback((event: React.FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    handleLogin();
  }, [handleLogin]);

  const goToSignatureStore = React.useCallback(() => {
    router.push('/signature-store');
  }, [router]);

  return (
    <main className="login">
      <Image src={logo} alt="Atom" />
      <form onSubmit={handleSubmit}>
        <input onChange={handleChange} type="email" name="email" placeholder="Email" />
        <input onChange={handleChange} type="password" name="senha" placeholder="Senha" />
        <button type="submit">Entrar</button>
        <button type="button" onClick={goToSignatureStore}>
          Assine Já!
        </button>
      </form>
    </main>
  );
}
