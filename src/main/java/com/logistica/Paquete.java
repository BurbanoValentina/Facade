package com.logistica;

public class Paquete {

    private final double pesoKg;
    private final String destino;
    private final boolean internacional;
    private final boolean materialPeligroso;

    public Paquete(double pesoKg, String destino, boolean internacional, boolean materialPeligroso) {
        this.pesoKg = pesoKg;
        this.destino = destino;
        this.internacional = internacional;
        this.materialPeligroso = materialPeligroso;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public String getDestino() {
        return destino;
    }

    public boolean isInternacional() {
        return internacional;
    }

    public boolean isMaterialPeligroso() {
        return materialPeligroso;
    }
}