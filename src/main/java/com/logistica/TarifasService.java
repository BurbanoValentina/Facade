package com.logistica;

public class TarifasService {

    // Very simple cost simulation
    public double calcularCosto(Paquete paquete) throws BusinessException {
        if (paquete.getPesoKg() <= 0) {
            throw new BusinessException("El peso del paquete debe ser mayor que cero.");
        }

        double base = 5000; // base fee
        double porKg = 2000 * paquete.getPesoKg();

        double costo = base + porKg;

        if (paquete.isInternacional()) {
            costo += 15000; // extra for international shipments
        }

        if (paquete.isMaterialPeligroso()) {
            costo += 20000; // extra handling fee
        }

        return costo;
    }
}