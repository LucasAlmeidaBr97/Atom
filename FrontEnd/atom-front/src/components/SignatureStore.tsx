"use client";

import { createNewSubscription, getUserSignature } from "@/service/SignatureService";
import { useContext, useEffect, useState } from "react";
import { useRouter } from "next/navigation";
import SignatureCard from "@/components/SignatureCard";
import { TypeSignature, Signature } from "@/types/Signature";
import AuthAlertModal from "@/components/AuthAlertModal";
import PaymentMethodSelector from "@/components/PaymentMethodSelector";
import { AuthContext } from "@/context/auth";
import "./SignatureStore.scss";
import React from "react";
import { isValidSignature, renewSignatureExpirationDate } from "@/service/SignatureService";

export default function SignatureStore() {
  const emailUser = localStorage.getItem("email");
  const [showAuthModal, setShowAuthModal] = useState(false);
  const router = useRouter();
  const [selectedPlan, setSelectedPlan] = useState<TypeSignature | null>(null);
  const { token } = useContext(AuthContext);
  const [userSignature, setUserSignature] = useState<Signature | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [isSignatureValid, setIsSignatureValid] = React.useState<boolean | null>(null);

  const COMMON_PLAN = {
    id: 1,
    typeSignature: "COMMON" as TypeSignature,
    description: "Acesso básico ao chat sem limites.",
    price: 19.90,
  };

  // const getActionLabel = () => "Adquirir";

  useEffect(() => {
    async function fetchSignature() {
      if (!emailUser) {
        setUserSignature(null);
        setIsSignatureValid(null);
        return;
      }

      try {
        const signatureData = await getUserSignature(emailUser);
        setUserSignature(signatureData);

        const valid = await isValidSignature(emailUser);
        setIsSignatureValid(valid === true);
      } catch (error) {
        console.error(error);
        setUserSignature(null);
        setIsSignatureValid(null);
      } finally {
        setIsLoading(false);
      }
    }

    fetchSignature();
  }, [emailUser]);

  useEffect(() => {
    async function init() {
      setIsLoading(true);
      const email = localStorage.getItem("email");

      if (email && token) {
        try {
          const signature = await getUserSignature(email);
          setUserSignature(signature);
        } catch{
          setUserSignature(null);
        }
      } else {
        setUserSignature(null);
      }

      setIsLoading(false);
    }

    init();
  }, [token]);

  // const handlePurchase = (actionType: "adquirir" | "renovar") => {
  const handlePurchase = () => {
    if (!token) {
      setShowAuthModal(true);
      return;
    }

    if (userSignature && isSignatureValid) {
      alert("Você já possui este plano ativo.");
      return;
    }

    setSelectedPlan(TypeSignature.COMMON);
    localStorage.setItem("selectedPlanId", TypeSignature.COMMON);
  };

  const handleCloseModal = () => {
    setShowAuthModal(false);
  };

  const handleLogin = () => {
    router.push("/");
  };

  const handleRegister = () => {
    router.push("/sign-up");
  };

  const handleCancelPayment = () => {
    localStorage.removeItem("selectedPlanId");
    setSelectedPlan(null);
  };

  const handleConfirmPayment = async () => {
    if (!token) {
      alert("Usuário não autenticado.");
      return;
    }

    const email = localStorage.getItem("email");
    if (!email) {
      alert("Email do usuário não encontrado.");
      return;
    }

    try {
      if (!userSignature) {
        await createNewSubscription(email, "COMMON");
        alert(`Assinatura COMUM adquirida com sucesso!`);
      } else if (userSignature.status === "INACTIVE") {
        await renewSignatureExpirationDate(email);
        alert("Assinatura renovada com sucesso!");
      } else {
        alert("Você já possui este plano ativo.");
        return;
      }

      setIsLoading(true);
      const updatedSignature = await getUserSignature(email);
      setUserSignature(updatedSignature);
      const valid = await isValidSignature(email);
      setIsSignatureValid(valid === true);
    } catch (error: unknown) {
      if (error instanceof Error) {
        alert("Erro ao processar assinatura: " + error.message);
      } else {
        alert("Erro ao processar assinatura: erro desconhecido");
      }
    } finally {
      setIsLoading(false);
      localStorage.removeItem("selectedPlanId");
      setSelectedPlan(null);
    }
  };

  return (
    <>
      {isLoading ? (
        <div className="flex justify-center items-center h-screen">
          <p className="text-lg font-medium">Carregando...</p>
        </div>
      ) : (
        <div className="relative p-4">
          {!token && (
            <button
              onClick={() => router.push("/")}
              className="absolute top-4 left-4 primaryButton"
            >
              Voltar para o Login
            </button>
          )}

          <div className="signaturesGrid">
            <SignatureCard
              key={COMMON_PLAN.id}
              typeSignature={COMMON_PLAN.typeSignature}
              description={COMMON_PLAN.description}
              price={COMMON_PLAN.price}
              onAction={handlePurchase}
              userSignature={userSignature}
            />

            {showAuthModal && (
              <AuthAlertModal
                onClose={handleCloseModal}
                onLogin={handleLogin}
                onRegister={handleRegister}
              />
            )}

            {selectedPlan && (
              <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50 p-4">
                <div className="bg-white rounded-lg p-6 max-w-md w-full max-h-full overflow-auto">
                  <h3 className="text-xl font-semibold text-center mb-4">
                    Forma de pagamento para <strong>{selectedPlan}</strong>
                  </h3>
                  <PaymentMethodSelector
                    pluginName={selectedPlan}
                    onCancel={handleCancelPayment}
                    onConfirm={handleConfirmPayment}
                  />
                </div>
              </div>
            )}
          </div>
        </div>
      )}
    </>
  );
}
