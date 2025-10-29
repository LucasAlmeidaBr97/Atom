'use client'; 

import { AuthContext } from '@/context/auth';
import { useRouter } from 'next/navigation';
import React from 'react';
import dynamic from 'next/dynamic';
import NavigationMenu from '@/components/NavigationMenu';
import { FaBars, FaTimes, FaPowerOff } from 'react-icons/fa';
import './page.scss';

const PluginStore = dynamic(() => import('@/components/PluginStore'), { ssr: false });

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
      {/* Botão de abrir/fechar menu lateral */}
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

      <div className='content'>
        <PluginStore />
      </div>  
    </main>
  );
}
