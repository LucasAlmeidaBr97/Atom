'use client';

import React from 'react';
import './TermsOfUse.scss';

const TermsOfUse: React.FC = () => {
  return (
    <div className="termsContainer p-6 max-w-4xl mx-auto">
      <h1 className="text-3xl font-bold mb-4">Termo de Uso</h1>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">1. Aceitação dos Termos</h2>
        <p>
          Este Termo de Uso regula a utilização do Atom, um serviço de conversação baseado na web. Ao se cadastrar e utilizar o Atom, o usuário declara ter lido, compreendido e concordado com os termos aqui estabelecidos. O acesso ao sistema é permitido apenas a maiores de 18 anos ou menores com autorização expressa de um responsável legal.
        </p>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">2. Cadastro e Assinatura</h2>
        <p>
          Para utilizar o Atom, o usuário deve criar uma conta fornecendo as seguintes informações: nome completo, e-mail e senha. O acesso ao sistema está condicionado à contratação de uma assinatura mensal no valor de R$ 19,90, com renovação automática, salvo cancelamento pelo usuário.
        </p>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">3. Funcionamento do Sistema</h2>
        <p>
          Após realizar o login na plataforma web, o usuário terá acesso à área de conversação do Atom, que funciona da seguinte forma:
        </p>
        <ul className="list-disc list-inside">
          <li>Após o login, o usuário poderá interagir com o serviço de conversação do Atom por meio de voz, que será transcrita e processada para gerar respostas automáticas.</li>
          <li>O sistema aplica filtros automáticos para identificar conteúdos sensíveis, como menções a situações de risco à vida.</li>
          <li>Caso identificado, o usuário receberá uma resposta de apoio com informações de ajuda especializada.</li>
          <li>As demais interações são geradas com auxílio de inteligência artificial, com mecanismos de segurança para garantir que as respostas sejam adequadas, respeitosas e seguras.</li>
          <li>As respostas são apresentadas no formato de áudio para o usuário.</li>
        </ul>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">4. Política de Conteúdo e Segurança</h2>
        <p>
          O Atom utiliza filtros automáticos para proteger os usuários de interações com conteúdo sensível ou perigoso. No entanto, o serviço não substitui atendimento médico, psicológico, jurídico ou de emergência. O conteúdo gerado é automatizado e deve ser interpretado com senso crítico pelo usuário.
        </p>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">5. Responsabilidades do Usuário</h2>
        <p>O usuário se compromete a:</p>
        <ul className="list-disc list-inside">
          <li>Fornecer informações verdadeiras e atualizadas;</li>
          <li>Utilizar o Atom de forma ética e legal;</li>
          <li>Não utilizar o serviço para disseminar conteúdo ilícito, ofensivo ou discriminatório;</li>
          <li>Manter em sigilo suas credenciais de acesso (e-mail e senha);</li>
          <li>Ser responsável pelas ações realizadas a partir de sua conta.</li>
        </ul>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">6. Cancelamento e Reembolso</h2>
        <p>
          A assinatura pode ser cancelada a qualquer momento. O cancelamento impede a cobrança nas próximas faturas, mas não implica reembolso dos valores já pagos no mês vigente.
        </p>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">7. Alterações no Termo de Uso</h2>
        <p>
          O Atom se reserva o direito de alterar este Termo de Uso a qualquer momento. As alterações serão comunicadas aos usuários por e-mail ou pela plataforma. O uso contínuo do serviço após as mudanças implica aceitação das novas condições.
        </p>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">8. Contato e Suporte</h2>
        <p>
          Em caso de dúvidas, sugestões ou problemas com o uso do Atom, entre em contato com a equipe de suporte: suporte@atom.com.br
        </p>
      </section>

      <h1 className="text-3xl font-bold mt-10 mb-4"> Política de Privacidade</h1>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">1. Introdução</h2>
        <p>
          Esta Política de Privacidade descreve como o serviço Atom coleta, usa, armazena e protege os dados pessoais dos usuários. Ao utilizar o Atom, o usuário concorda com esta política e autoriza o tratamento de seus dados conforme aqui descrito.
        </p>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">2. Dados Coletados</h2>
        <p>O Atom coleta as seguintes informações para funcionamento da plataforma:</p>
        <ul className="list-disc list-inside">
          <li>Nome, e-mail e senha (informações de cadastro)</li>
          <li>Dados de voz e texto usados nas conversas</li>
          <li>Informações de pagamento relacionadas à assinatura mensal</li>
        </ul>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">3. Uso dos Dados</h2>
        <p>Os dados são utilizados para:</p>
        <ul className="list-disc list-inside">
          <li>Identificar e autenticar o usuário</li>
          <li>Processar interações por voz e texto</li>
          <li>Analisar automaticamente o conteúdo para promover segurança e bem-estar</li>
          <li>Gerar respostas automáticas e seguras</li>
          <li>Gerenciar a assinatura e o acesso ao serviço</li>
        </ul>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">4. Segurança das Informações</h2>
        <p>
          O Atom adota medidas técnicas e organizacionais para proteger os dados pessoais contra acessos não autorizados, vazamentos e usos indevidos. As informações são armazenadas de forma segura e tratadas com confidencialidade.
        </p>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">5. Compartilhamento de Dados</h2>
        <p>
          Os dados do usuário não são compartilhados com terceiros, exceto quando necessário para:
        </p>
        <ul className="list-disc list-inside">
          <li>Processamento de pagamento por meio de plataformas seguras</li>
          <li>Cumprimento de obrigações legais ou ordem judicial</li>
        </ul>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">6. Direitos do Usuário</h2>
        <p>
          De acordo com a LGPD, o usuário pode a qualquer momento:
        </p>
        <ul className="list-disc list-inside">
          <li>Acessar ou corrigir seus dados</li>
          <li>Solicitar a exclusão da conta</li>
          <li>Revogar o consentimento de uso</li>
          <li>Obter informações sobre o tratamento dos dados</li>
        </ul>
        <p>
          Para exercer esses direitos, o usuário deve entrar em contato pelo e-mail: privacidade@atom.com.br
        </p>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">7. Armazenamento dos Dados</h2>
        <p>
          Os dados são mantidos apenas pelo tempo necessário ao funcionamento do serviço. Ao excluir a conta, as informações do usuário serão removidas dos sistemas ativos, salvo obrigações legais.
        </p>
      </section>

      <section className="mb-6">
        <h2 className="text-xl font-semibold mb-2">8. Alterações nesta Política</h2>
        <p>
          Esta política poderá ser atualizada a qualquer momento. As alterações serão comunicadas por e-mail.
        </p>
      </section>
    </div>
  );
};

export default TermsOfUse;
