package com.seuprojeto.usuarios.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class MercadoPagoService {

    @Value("${MERCADOPAGO_ACCESS_TOKEN}")
    private String accessToken;

    private final RestTemplate restTemplate = new RestTemplate();

    public Map<String, Object> criarPreferencia(String titulo, Integer quantidade, Double preco) {

        String url = "https://api.mercadopago.com/checkout/preferences";

        Map<String, Object> item = new HashMap<>();
        item.put("title", titulo);
        item.put("quantity", quantidade);
        item.put("unit_price", preco);

        Map<String, Object> body = new HashMap<>();
        body.put("items", List.of(item));

        Map<String, String> backUrls = new HashMap<>();
        backUrls.put("success", "http://localhost:5173/pagamento-sucesso");
        backUrls.put("failure", "http://localhost:5173/pagamento-falha");
        backUrls.put("pending", "http://localhost:5173/pagamento-pendente");

        body.put("back_urls", backUrls);
        body.put("auto_return", "approved");

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<Map> response =
                    restTemplate.exchange(url, HttpMethod.POST, entity, Map.class);

            return response.getBody();

        } catch (Exception e) {
            log.error("Erro ao criar preferência", e);
            throw new RuntimeException("Erro ao criar pagamento.");
        }
    }
}
