'use client';

import { useRouter } from 'next/navigation';
import React from 'react';
import { AuthContext } from '@/context/auth';
import './NavigationMenu.scss';

type NavigationMenuProps = {
  open: boolean;
};

export default function NavigationMenu({ open }: NavigationMenuProps) {
  const router = useRouter();
  const { token, handleLogout } = React.useContext(AuthContext);

  if (!token) {
    return null; 
  }

  const menuItems = [
    { label: 'Atom', path: '/chat' },
    { label: 'Loja de Plugins', path: '/plugin-store' },
    { label: 'Loja de Assinaturas', path: '/signature-store' },
    { label: 'Meus Plugins', path: '/my-plugins' },
    { label: 'Termos de Uso', path: '/terms'},
  ];

  return (
    <nav className={`nav-tabs ${open ? 'open' : ''}`} aria-hidden={!open}>
      {menuItems.map((item) => {
        if (item.label === 'Sair') {
          return (
            <button
              key={item.label}
              onClick={() => {
                handleLogout();
              }}
            >
              {item.label}
            </button>
          );
        }
        return (
          <button
            key={item.path}
            onClick={() => router.push(item.path)}
          >
            {item.label}
          </button>
        );
      })}
    </nav>
  );
}
