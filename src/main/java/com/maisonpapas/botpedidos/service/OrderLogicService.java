package com.maisonpapas.botpedidos.service;

import com.maisonpapas.botpedidos.model.MenuItem;
import org.springframework.stereotype.Service;

@Service
public class OrderLogicService {

    public String procesarMensaje(String mensajeRecibido) {
        if (mensajeRecibido == null || mensajeRecibido.trim().isEmpty()) {
            return "🤖 Por favor, ingresa un código válido para procesar tu solicitud.";
        }

        // Normalización de la entrada del usuario
        String codigoLimpio = mensajeRecibido.trim().toUpperCase();

        try {
            MenuItem itemElegido = MenuItem.valueOf(codigoLimpio);
            return generarTicket(itemElegido);
        } catch (IllegalArgumentException e) {
            return "🤖 Ups, no reconozco ese código en el menú de Maison Papas. Escribe MENU para ver las opciones disponibles.";
        }
    }

    private String generarTicket(MenuItem item) {
        StringBuilder respuesta = new StringBuilder();

        respuesta.append("¡Excelente elección! 🍟🏡\n\n");
        respuesta.append("Para procesar tu pedido de (1) ").append(item.getDescripcion());
        respuesta.append(" por un valor de $").append(item.getPrecio()).append(", ");
        respuesta.append("por favor COPIA, LLENA y ENVÍA esta plantilla:\n\n");
        respuesta.append("📝 MI PEDIDO\n");
        respuesta.append("- Producto: ").append(item.getDescripcion()).append("\n");
        respuesta.append("- Adiciones extras (Ej: Queso $1500 o Ninguna): \n");
        respuesta.append("- Nombre completo: \n");
        respuesta.append("- Dirección de entrega y Barrio: \n");
        respuesta.append("- Método de pago (Efectivo/Transferencia): \n\n");
        respuesta.append("¡Una vez la envíes, confirmaremos tu despacho! 🛵");

        return respuesta.toString();
    }
}