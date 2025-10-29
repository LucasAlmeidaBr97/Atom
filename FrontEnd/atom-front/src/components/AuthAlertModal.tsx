import React from "react";
import styles from "./AuthAlertModal.module.scss";

interface AuthAlertModalProps {
  onClose: () => void;
  onLogin: () => void;
  onRegister: () => void;
}

export default function AuthAlertModal({ onClose, onLogin, onRegister }: AuthAlertModalProps) {
  return (
    <div className={styles.overlay} onClick={onClose}>
      <div className={styles.modal} onClick={e => e.stopPropagation()}>
        <h3 className={styles.title}>Atenção</h3>
        <p className={styles.message}>
          Você precisa estar logado para continuar. Deseja fazer login ou se cadastrar?
        </p>

        <div className={styles.actions}>
          <button className={styles.buttonLogin} onClick={onLogin}>Login</button>
          <button className={styles.buttonRegister} onClick={onRegister}>Cadastro</button>
        </div>
      </div>
    </div>
  );
}
