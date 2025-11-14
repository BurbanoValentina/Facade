package com.logistica;

public class LabelPrinter {

    public String imprimirEtiqueta(Paquete paquete, String tracking, double costo, String bodegaAsignada) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== ETIQUETA DE ENVÍO =====\n");
        sb.append("Tracking: ").append(tracking).append("\n");
        sb.append("Destino: ").append(paquete.getDestino()).append("\n");
        sb.append("Peso: ").append(String.format("%.2f", paquete.getPesoKg())).append(" kg\n");
        sb.append("Internacional: ").append(paquete.isInternacional() ? "Sí" : "No").append("\n");
        sb.append("Material peligroso: ").append(paquete.isMaterialPeligroso() ? "Sí" : "No").append("\n");
        sb.append("Bodega: ").append(bodegaAsignada).append("\n");
        sb.append("Costo: $").append(String.format("%.2f", costo)).append("\n");
        sb.append("=============================\n");

        String etiqueta = sb.toString();
        System.out.println(etiqueta);
        return etiqueta;
    }
}