package com.seuprojeto.usuarios.controllers;

import com.seuprojeto.usuarios.services.MercadoPagoWebhookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.util.Map;

@RestController
@RequestMapping("/webhook/mercadopago")
@RequiredArgsConstructor
@Slf4j
public class WebhookController {

    private final MercadoPagoWebhookService webhookService;

    /**
     * O Mercado Pago pode notificar de duas formas:
     * 1) POST com JSON no body { "type":"payment", "data":{ "id":"..." } }
     * 2) POST/GET com query params ?topic=payment&id=12345  (algumas integrações usam assim)
     *
     * Esse endpoint aceita ambos. O corpo pode ser nulo.
     */
    @RequestMapping(method = {RequestMethod.POST, RequestMethod.GET})
    public ResponseEntity<String> receberWebhook(
            @RequestParam(required = false) Map<String, String> queryParams,
            @RequestBody(required = false) Map<String, Object> body,
            HttpServletRequest rawRequest
    ) {
        try {
            // Log minimal
            log.info("Webhook recebido - queryParams: {}, body: {}", queryParams, body);

            // Caso venha via query params (ex: ?topic=payment&id=123)
            if (queryParams != null && (queryParams.containsKey("topic") || queryParams.containsKey("id"))) {
                webhookService.processarNotificacaoPorQuery(queryParams);
                return ResponseEntity.ok("Recebido (query)");
            }

            // Caso venha via JSON no body
            if (body != null && !body.isEmpty()) {
                webhookService.processarWebhook(body);
                return ResponseEntity.ok("Recebido (body)");
            }

            // Tentar ler raw body (fallback)
            try {
                StringBuilder sb = new StringBuilder();
                BufferedReader reader = rawRequest.getReader();
                String line;
                while ((line = reader.readLine()) != null) sb.append(line);
                String raw = sb.toString().trim();
                if (!raw.isEmpty()) {
                    log.info("Raw body recebido: {}", raw);
                    // Não estamos parseando aqui, deixar service validar caso queira
                }
            } catch (Exception ex) {
                // ignore
            }

            log.warn("Webhook recebido sem conteúdo válido");
            return ResponseEntity.badRequest().body("Sem conteúdo");
        } catch (Exception e) {
            log.error("Erro processando webhook", e);
            return ResponseEntity.status(500).body("Erro interno");
        }
    }
}
