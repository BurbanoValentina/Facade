package com.logistica;

public class EmailNotifier {

    public String enviarConfirmacion(Cliente cliente, String tracking, double costo) {
        // Simulated email sending
        String msg = "Se envió un correo a " + cliente.getEmail()
                + " con la guía " + tracking
                + " y costo total: $" + String.format("%.2f", costo);
        System.out.println(msg);
        return msg;
    }
}