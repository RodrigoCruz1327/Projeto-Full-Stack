package com.seuprojeto.usuarios.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import com.seuprojeto.usuarios.services.MercadoPagoService;

@RestController // Define que essa classe expõe endpoints REST (retorna JSON automaticamente)
@RequestMapping("/pagamentos") // Caminho base: tudo aqui começa com /pagamentos
@RequiredArgsConstructor // Lombok cria automaticamente o construtor com os atributos final
public class PagamentoController {

    // Service responsável por integrar com o Mercado Pago
    private final MercadoPagoService mercadoPagoService;

    // Endpoint para criar uma preferência de pagamento
    // URL final: POST /pagamentos/create-preference
    @PostMapping("/create-preference")
    public Map<String, Object> criarPreferencia(@RequestBody Map<String, Object> body) {

        // Validação manual simples para evitar NullPointerException
        // Garante que o corpo da requisição exista
        // e que os campos obrigatórios estejam presentes
        if (body == null 
            || body.get("titulo") == null 
            || body.get("quantidade") == null 
            || body.get("preco") == null) {
            
            // Lança erro caso falte algum campo obrigatório
            throw new IllegalArgumentException(
                "Payload inválido: título, quantidade e preço são obrigatórios."
            );
        }

        // Extrai os valores do Map recebido no JSON
        // Converte tudo para o tipo correto

        String titulo = body.get("titulo").toString();

        // Converte para Integer
        Integer quantidade = Integer.parseInt(
            body.get("quantidade").toString()
        );

        // Converte para Double
        Double preco = Double.parseDouble(
            body.get("preco").toString()
        );

        // Chama o service que realmente cria a preferência no Mercado Pago
        // Esse método provavelmente:
        // 1. Cria o objeto de pagamento
        // 2. Chama a API do Mercado Pago
        // 3. Retorna id, link de checkout ou dados da preferência
        return mercadoPagoService.criarPreferencia(titulo, quantidade, preco);
    }
}