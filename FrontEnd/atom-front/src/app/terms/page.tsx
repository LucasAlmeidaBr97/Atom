'use client';

import React from 'react';
import { AuthContext } from '@/context/auth';
import NavigationMenu from '@/components/NavigationMenu';
import TermsOfUse from '@/components/TermsOfUse';
import { FaBars, FaTimes, FaPowerOff } from 'react-icons/fa';

const TermsPage = () => {
  const { handleLogout } = React.useContext(AuthContext);
  const [menuOpen, setMenuOpen] = React.useState(false);

  return (
    <main className="plugin-store">
      {/* Botão do menu */}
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
        <TermsOfUse />
      </div>
    </main>
  );
};

export default TermsPage;
