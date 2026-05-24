package com.maisonpapas.botpedidos.controller;

import com.maisonpapas.botpedidos.service.OrderLogicService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/webhook")
public class WebhookController {

    private final OrderLogicService orderLogic;

    // Inyección de dependencias mediante constructor (Buenas prácticas de diseño)
    public WebhookController(OrderLogicService orderLogic) {
        this.orderLogic = orderLogic;
    }

    @PostMapping
    public String recibirMensajeWhatsApp(@RequestBody Map<String, String> payload) {
        // Obtenemos el texto plano enviado desde el dispositivo móvil
        String mensajeCliente = payload.get("message");
        return orderLogic.procesarMensaje(mensajeCliente);
    }
}