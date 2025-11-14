package com.logistica;

public class InventarioBodegasService {

    public String asignarRuta(Paquete paquete) {
        if (paquete.isInternacional()) {
            return "Bodega Internacional - Terminal A";
        } else {
            return "Bodega Nacional - Centro " + paquete.getDestino().toUpperCase();
        }
    }
}