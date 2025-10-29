'use client';

import React from 'react';
import dynamic from 'next/dynamic';
import NavigationMenu from '@/components/NavigationMenu';
import { FaBars, FaTimes } from 'react-icons/fa'; // Incluído ícone de power
import './page.scss';

const SignatureStore = dynamic(() => import('@/components/SignatureStore'), { ssr: false });

export default function SignaturePage() {
  const [menuOpen, setMenuOpen] = React.useState(false);


  return (
    <main className="plugin-store">
      <button 
        className="menu-toggle-btn"
        onClick={() => setMenuOpen(!menuOpen)}
        aria-label={menuOpen ? "Fechar menu" : "Abrir menu"}
      >
        {menuOpen ? <FaTimes /> : <FaBars />}
      </button>

      <NavigationMenu open={menuOpen} />

      <div className="content">
        <SignatureStore />
      </div>
    </main>
  );
}
