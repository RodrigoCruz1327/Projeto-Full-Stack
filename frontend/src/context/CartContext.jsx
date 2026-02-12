import { createContext, useContext, useState, useEffect } from "react";

const CartContext = createContext();

export function CartProvider({ children }) {
  const [cart, setCart] = useState([]);

  // Carregar do localStorage
  useEffect(() => {
    const saved = localStorage.getItem("cart");
    if (saved) setCart(JSON.parse(saved));
  }, []);

  // Salvar no localStorage
  useEffect(() => {
    localStorage.setItem("cart", JSON.stringify(cart));
  }, [cart]);

  // Normalizar o produto para um formato único
  function normalize(produto) {
    return {
      id: produto.id || produto.idProduto,
      nome: produto.nome,
      valor: Number(produto.valor ?? produto.preco),
      imagem: produto.img || produto.imagem,
    };
  }

  function addToCart(produto) {
    const p = normalize(produto);

    setCart((prev) => {
      const existing = prev.find((item) => item.id === p.id);

      if (existing) {
        return prev.map((item) =>
          item.id === p.id ? { ...item, quantidade: item.quantidade + 1 } : item
        );
      }

      return [...prev, { ...p, quantidade: 1 }];
    });
  }

  function updateQty(id, quantidade) {
    setCart((prev) =>
      prev.map((item) =>
        item.id === id ? { ...item, quantidade } : item
      )
    );
  }

  function removeFromCart(id) {
    setCart((prev) => prev.filter((item) => item.id !== id));
  }

  function clear() {
    setCart([]);
  }

  const totalItems = cart.reduce((acc, item) => acc + item.quantidade, 0);

  const totalValue = cart.reduce(
    (acc, item) => acc + item.valor * item.quantidade,
    0
  );

  return (
    <CartContext.Provider
      value={{ cart, addToCart, updateQty, removeFromCart, totalItems, totalValue, clear }}
    >
      {children}
    </CartContext.Provider>
  );
}

export function useCart() {
  return useContext(CartContext);
}
