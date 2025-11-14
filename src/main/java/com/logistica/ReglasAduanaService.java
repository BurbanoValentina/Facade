package com.logistica;

public class ReglasAduanaService {

    public void validar(Paquete paquete) throws BusinessException {
        if (paquete.isInternacional() && paquete.isMaterialPeligroso()) {
            throw new BusinessException("No se permite enviar material peligroso en envíos internacionales.");
        }
        // You can add more complex rules here if needed
    }
}