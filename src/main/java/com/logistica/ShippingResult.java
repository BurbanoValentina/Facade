package com.logistica;

public class ShippingResult {

    private final String tracking;
    private final double costo;
    private final String bodegaAsignada;
    private final String detalle;

    public ShippingResult(String tracking, double costo, String bodegaAsignada, String detalle) {
        this.tracking = tracking;
        this.costo = costo;
        this.bodegaAsignada = bodegaAsignada;
        this.detalle = detalle;
    }

    public String getTracking() {
        return tracking;
    }

    public double getCosto() {
        return costo;
    }

    public String getBodegaAsignada() {
        return bodegaAsignada;
    }

    public String getDetalle() {
        return detalle;
    }
}