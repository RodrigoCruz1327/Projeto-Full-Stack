
import { motion } from "framer-motion";
import "./Home.css";

export default function Home() {
  return (
    <div className="home-container">

      {/* ==== BACKGROUND ANIMADO ==== */}
      <div className="animated-bg"></div>

      {/* ==== HERO SECTION ==== */}
      <section className="hero">
        <motion.h1 
          initial={{ opacity: 0, y: -20 }} 
          animate={{ opacity: 1, y: 0 }} 
          transition={{ duration: 0.6 }}
        >
          Encontre Suplementos Que Transformam a Sua Performance
        </motion.h1>

        <motion.p
          initial={{ opacity: 0, y: 20 }} 
          animate={{ opacity: 1, y: 0 }} 
          transition={{ duration: 0.8 }}
        >
          Qualidade premium, entrega rápida e os melhores preços do mercado.
        </motion.p>

        <motion.a 
          href="/produtos"
          className="hero-button"
          whileHover={{ scale: 1.05 }}
          whileTap={{ scale: 0.98 }}
        >
          Ver Produtos
        </motion.a>
      </section>

      {/* ==== CARDS ==== */}
      <section className="features">
        <motion.div 
          className="feature-card"
          whileHover={{ y: -6 }}
        >
          <h3>Entrega Rápida</h3>
          <p>Receba seus produtos em poucos dias, de forma segura.</p>
        </motion.div>

        <motion.div 
          className="feature-card"
          whileHover={{ y: -6 }}
        >
          <h3>Produtos Originais</h3>
          <p>Garantia total de autenticidade e procedência.</p>
        </motion.div>

        <motion.div 
          className="feature-card"
          whileHover={{ y: -6 }}
        >
          <h3>Suporte Humanizado</h3>
          <p>Fale com quem realmente entende do assunto.</p>
        </motion.div>
      </section>

    </div>
  );
}

