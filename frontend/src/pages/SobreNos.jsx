import React from "react";
import "./SobreNos.css";

export default function SobreNos() {
  return (
    <div className="sobre-container">
      <div className="animated-bg"></div>

      <section className="sobre-header">
        <h1>Sobre Nós</h1>
        <p>
          Somos apaixonados por performance, saúde e bem-estar. Nossa missão é
          oferecer produtos reais, de qualidade e atendimento humano.
        </p>
      </section>

      <section className="sobre-section">
        <h2>Nossa História</h2>
        <p>
          Nascemos com o objetivo de transformar vidas através da disciplina,
          foco e evolução contínua. Cada produto é escolhido com responsabilidade
          e compromisso com a sua saúde.
        </p>
      </section>

      <section className="sobre-section">
        <h2>Nossos Valores</h2>
        <ul className="valores-lista">
          <li>✔ Qualidade acima de tudo</li>
          <li>✔ Transparência sempre</li>
          <li>✔ Respeito ao cliente</li>
          <li>✔ Evolução constante</li>
        </ul>
      </section>

      <section id="contato" className="contato-section">
        <h2>Contato</h2>
        <p>Fale com nossa equipe 😊</p>

        <div className="contato-cards">
          <div className="contato-card">
            <h3>WhatsApp</h3>
            <p>(00) 0000-0000</p>
          </div>

          <div className="contato-card">
            <h3>Email</h3>
            <p>academia@gmail.com</p>
          </div>

          <div className="contato-card">
            <h3>Instagram</h3>
            <p>@mundo_fitness</p>
          </div>
        </div>
      </section>

<a
  href="https://instagram.com/r_odrigomelo"
  target="_blank"
  rel="noopener noreferrer"
  className="botao-contato-link"
>
  Instagram da Página
</a>
</div>
  );
}

