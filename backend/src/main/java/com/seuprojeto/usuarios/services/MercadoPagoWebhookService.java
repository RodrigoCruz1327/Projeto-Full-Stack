package com.seuprojeto.usuarios.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class MercadoPagoWebhookService {

    @Value("${MERCADOPAGO_ACCESS_TOKEN}")
    private String accessToken;

    private final RestTemplate restTemplate = new RestTemplate();

    // já existente
    public void processarWebhook(Map<String, Object> body) {
        if (body == null) {
            log.warn("Webhook ignorado: body null");
            return;
        }
        Object typeObj = body.get("type");
        if (typeObj == null) {
            log.warn("Webhook ignorado: sem campo 'type'");
            return;
        }
        String tipo = typeObj.toString();
        if (!"payment".equals(tipo)) {
            log.info("Webhook ignorado. Tipo recebido: {}", tipo);
            return;
        }
        Map<String, Object> data = (Map<String, Object>) body.get("data");
        if (data == null || data.get("id") == null) {
            log.warn("Webhook inválido: data ou data.id ausente");
            return;
        }
        String pagamentoId = data.get("id").toString();
        log.info("🔍 Consultando pagamento {}", pagamentoId);
        consultarPagamento(pagamentoId);
    }

    // Novo: quando MP envia ?topic=payment&id=123 ou ?type=payment&id=123
    public void processarNotificacaoPorQuery(Map<String, String> queryParams) {
        if (queryParams == null || queryParams.isEmpty()) {
            log.warn("Notificação por query vazia");
            return;
        }

        String id = queryParams.get("id");
        String topic = queryParams.get("topic");
        if (id == null) {
            id = queryParams.get("payment_id"); // alternativa
        }
        if (id == null) {
            log.warn("Notificação sem id");
            return;
        }

        log.info("Notificação via query - topic: {}, id: {}", topic, id);

        // O MP costuma enviar topic=payment — garantir que seja pagamento
        if (topic != null && !topic.equals("payment")) {
            log.info("Notificação de outro tópico (ignorada): {}", topic);
            return;
        }

        consultarPagamento(id);
    }

    private void consultarPagamento(String pagId) {
        try {
            String url = "https://api.mercadopago.com/v1/payments/" + pagId;
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(accessToken);
            HttpEntity<Void> entity = new HttpEntity<>(headers);

            ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);
            Map<String, Object> info = response.getBody();
            if (info == null) {
                log.error("Resposta vazia do Mercado Pago para id {}", pagId);
                return;
            }

            String status = info.get("status") != null ? info.get("status").toString() : "unknown";
            log.info("📌 STATUS DO PAGAMENTO {} → {}", pagId, status);

            switch (status) {
                case "approved":
                    salvarPedidoPago(info);
                    break;
                case "rejected":
                case "cancelled":
                    log.warn("Pagamento {} com status {}", pagId, status);
                    break;
                default:
                    log.info("Pagamento {} em outro status: {}", pagId, status);
            }
        } catch (Exception e) {
            log.error("Erro ao consultar pagamento {}", pagId, e);
        }
    }

    private void salvarPedidoPago(Map<String, Object> dados) {
        log.info("💾 Salvando pedido no banco: {}", dados);
        // TODO: implementar integração real com PedidoRepository
    }
}
