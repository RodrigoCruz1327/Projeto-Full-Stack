import { BrowserRouter, Routes, Route } from "react-router-dom";
import Home from "./pages/Home";
import Produtos from "./pages/Produtos";
import ProdutoDetalhes from "./pages/ProdutoDetalhes";
import Checkout from "./pages/Checkout";
import { CartProvider } from "./context/CartContext";
import { AuthProvider } from "./context/AuthContext"; // ⬅ IMPORTANTE
import Navbar from "./components/Navbar";
import SobreNos from "./pages/SobreNos";
import Cart from "./pages/Cart";
import Login from "./pages/Login";
import Register from "./pages/Register";

export default function App() {
  return (
    <AuthProvider>       {/* ⬅ ADICIONADO */}
      <CartProvider>

        <BrowserRouter>

          <Navbar />

          <Routes>
            <Route path="/register" element={<Register />} />
            <Route path="/login" element={<Login />} />
            <Route path="/carrinho" element={<Cart />} />
            <Route path="/sobre-nos" element={<SobreNos />} />   
            <Route path="/" element={<Home />} />
            <Route path="/home" element={<Home />} />
            <Route path="/produtos" element={<Produtos />} />
            <Route path="/produtos/:id" element={<ProdutoDetalhes />} />
            <Route path="/checkout" element={<Checkout />} />
          </Routes>

        </BrowserRouter>

      </CartProvider>
    </AuthProvider>
  );
}
