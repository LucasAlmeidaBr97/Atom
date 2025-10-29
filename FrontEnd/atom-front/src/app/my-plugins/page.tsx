'use client';

import { AuthContext } from '@/context/auth';
import { useRouter } from 'next/navigation';
import React from 'react';
import dynamic from 'next/dynamic';
import NavigationMenu from '@/components/NavigationMenu';
import { FaBars, FaTimes, FaPowerOff } from 'react-icons/fa'; // Adicionado ícone de logout
import './page.scss';

const MyPlugin = dynamic(() => import('@/components/MyPlugin'), { ssr: false });

export default function PluginPage() {
  const { token, handleLogout } = React.useContext(AuthContext);
  const router = useRouter();
  const [menuOpen, setMenuOpen] = React.useState(false);

  React.useEffect(() => {
    if (!token) {
      router.replace('/');
    }
  }, [token, router]);

  if (!token) {
    return null;
  }

  return (
    <main className="plugin-store">
      <button
        className="menu-toggle-btn"
        onClick={() => setMenuOpen(!menuOpen)}
        aria-label={menuOpen ? 'Fechar menu' : 'Abrir menu'}
      >
        {menuOpen ? <FaTimes /> : <FaBars />}
      </button>

      {/* Botão de logout */}
      <button
        className="logout-btn"
        onClick={handleLogout}
        aria-label="Sair"
      >
        <FaPowerOff />
      </button>

      <NavigationMenu open={menuOpen} />

      <div className="content">
        <MyPlugin />
      </div>
    </main>
  );
}
