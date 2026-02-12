package com.seuprojeto.usuarios.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import com.seuprojeto.usuarios.services.MercadoPagoService;

@RestController
@RequestMapping("/pagamentos")
@RequiredArgsConstructor
public class PagamentoController {

    private final MercadoPagoService mercadoPagoService;

    @PostMapping("/create-preference")
    public Map<String, Object> criarPreferencia(@RequestBody Map<String, Object> body) {

        // validações básicas para evitar NPE
        if (body == null || body.get("titulo") == null || body.get("quantidade") == null || body.get("preco") == null) {
            throw new IllegalArgumentException("Payload inválido: título, quantidade e preço são obrigatórios.");
        }

        String titulo = body.get("titulo").toString();
        Integer quantidade = Integer.parseInt(body.get("quantidade").toString());
        Double preco = Double.parseDouble(body.get("preco").toString());

        return mercadoPagoService.criarPreferencia(titulo, quantidade, preco);
    }
}
