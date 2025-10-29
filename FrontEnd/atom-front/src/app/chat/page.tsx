"use client";

import { AuthContext } from '@/context/auth';
import service from '@/service';
import Image from 'next/image';
import { useRouter } from 'next/navigation';
import React from 'react';
import atomRosto from '../../assets/atom-rosto.png';
import atomFalando from '../../assets/atom-falando.gif';
import { FaMicrophone, FaBars, FaTimes, FaPowerOff } from "react-icons/fa";
import NavigationMenu from '@/components/NavigationMenu';
import './page.scss';

function Chat() {
  const { token, handleLogout } = React.useContext(AuthContext);
  const router = useRouter();
  const [speaking, setSpeaking] = React.useState(false);
  const [recording, setRecording] = React.useState(false);
  const [menuOpen, setMenuOpen] = React.useState(false);

  React.useLayoutEffect(() => {
    // Retorna para tela de Login caso não haja autenticação
    if (!token) {
      router.replace("/");
    }
  }, [router, token]);

  function handleOnrecord() {
    const SpeechRecognition =
      window.SpeechRecognition || window.webkitSpeechRecognition;
    const recognition = new SpeechRecognition();
    recognition.lang = "pt-BR";

    setRecording(true);

    recognition.onresult = async (event) => {
      const transcript = event.results[0][0].transcript;
      sendMessage(transcript);
      setRecording(false);
    };

    recognition.start();
  }

  async function sendMessage(mensagem: string) {
    if (!token) {
      router.replace("/");
      return;
    }

    const resp = await service.post.chat({ mensagem }, token);
    if (resp.ok) {
      const data = await resp.text();
      speakText(data);
    }
  }

  function speakText(text: string) {
    const utterance = new SpeechSynthesisUtterance(text);
    utterance.lang = "pt-BR";

    utterance.onend = () => setSpeaking(false);
    utterance.onerror = () => setSpeaking(false);

    setSpeaking(true);
    window.speechSynthesis.speak(utterance);
  }

  return (
    <main className="plugin-store">
      {/* Botão de menu */}
      <button
        className="menu-toggle-btn"
        onClick={() => setMenuOpen(!menuOpen)}
        aria-label={menuOpen ? "Fechar menu" : "Abrir menu"}
      >
        {menuOpen ? <FaTimes /> : <FaBars />}
      </button>

      {/* Botão de sair */}
      <button
        className="logout-btn"
        onClick={() => handleLogout()}
        aria-label="Sair"
      >
        <FaPowerOff />
      </button>

      <NavigationMenu open={menuOpen} />

      <div className="content chat">
        {!speaking && <Image src={atomRosto} alt="Atom olhando para você" />}
        {speaking && <Image src={atomFalando} alt="Atom falando com você" />}
        <button onClick={handleOnrecord} disabled={speaking || recording}>
          <FaMicrophone />
        </button>
      </div>
    </main>
  );
}

export default Chat;
