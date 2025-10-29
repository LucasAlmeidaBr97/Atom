'use client';

import React, { useState } from "react";
import Image from "next/image";
import logo from "../assets/logo.png";
import styles from "./SignUpForm.module.scss";
import Link from "next/link";
import { createUser, UserData } from "@/service/SignUpService";
import { createNewSubscription } from "@/service/SignatureService";
import PaymentMethodSelector from "./PaymentMethodSelector";
import { useRouter } from "next/navigation";
import service from '@/service/index';

export default function SignUpForm() {
  const [formData, setFormData] = useState<UserData>({
    nome: "",
    email: "",
    senha: "",
  });

  const [error, setError] = useState<string | null>(null);
  const [showPaymentSelector, setShowPaymentSelector] = useState(false);
  const [emailCreated, setEmailCreated] = useState<string | null>(null);
  const [loading, setLoading] = React.useState(false);
  const router = useRouter();


  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    setError(null);
    setLoading(true);
    try {
      const newUser = await createUser(formData);
      console.log("Usuário criado:", newUser);


      localStorage.removeItem("token");
      const response = await service.post.login({ email: formData.email, senha: formData.senha });
      if (!response.ok) {
        const errorText = await response.text();
        throw new Error(errorText || "Falha no login");
      }

      const text = await response.text();
      const data = text ? JSON.parse(text) : null;

      if (!data || !data.token) {
        throw new Error("Token não recebido no login");
      }

      localStorage.setItem("token", data.token);
      console.log("Login realizado com sucesso");

      setEmailCreated(formData.email);
      setShowPaymentSelector(true);
      setError(null);
    } catch (err: unknown) {
      if (err instanceof Error) {
        console.error("Erro:", err.message);
        setError(err.message);
      } else {
        console.error("Erro desconhecido:", err);
        setError("Ocorreu um erro inesperado.");
      }
    } finally {
      setLoading(false);
    }
  };

  const handleConfirmPayment = async () => {
    if (!emailCreated) return;

    setLoading(true);
    try {
      await createNewSubscription(emailCreated, "COMMON");
      alert("Pagamento confirmado e assinatura criada!");
      setShowPaymentSelector(false);
      router.push("/");
    } catch (error: unknown) {
      if (error instanceof Error) {
        alert(`Erro: ${error.message}`);
      } else {
        alert("Erro desconhecido.");
      }
    } finally {
      setLoading(false);
    }
  };

  const handleCancelPayment = () => {
    setShowPaymentSelector(false);
  };

  return (
    <main className={styles.container}>
      <div className={styles.card}>
        <Image src={logo} alt="Atom" width={140} style={{ marginBottom: "1rem" }} />
        <h2 style={{ marginBottom: "1rem" }}>Criar conta</h2>

        {error && <p className={styles.error}>{error}</p>}

        <form onSubmit={handleSubmit} className={styles.form}>
          <input
            type="text"
            name="nome"
            placeholder="Nome completo"
            value={formData.nome}
            onChange={handleChange}
            className={styles.input}
          />
          <input
            type="email"
            name="email"
            placeholder="Email"
            value={formData.email}
            onChange={handleChange}
            className={styles.input}
          />
          <input
            type="password"
            name="senha"
            placeholder="Senha"
            value={formData.senha}
            onChange={handleChange}
            className={styles.input}
          />
          <button type="submit" className={styles.button}>
            Cadastrar
          </button>

          {loading && <p>Processando pagamento...</p>}
        </form>

        <p className={styles.loginRedirect}>
          Já tem conta?{" "}
          <Link href="/" className={styles.link}>
            Faça login
          </Link>
        </p>
      </div>

      {showPaymentSelector && (
        <PaymentMethodSelector
          pluginName="Assinatura"
          onCancel={handleCancelPayment}
          onConfirm={handleConfirmPayment}
        />
      )}
    </main>
  );
}
