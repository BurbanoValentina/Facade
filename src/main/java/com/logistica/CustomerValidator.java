package com.logistica;

public class CustomerValidator {

    public void validar(Cliente cliente) throws BusinessException {
        if (cliente == null) {
            throw new BusinessException("El cliente es obligatorio.");
        }
        if (cliente.getNombre() == null || cliente.getNombre().trim().isEmpty()) {
            throw new BusinessException("El nombre del cliente es obligatorio.");
        }
        if (cliente.getEmail() == null || cliente.getEmail().trim().isEmpty()
                || !cliente.getEmail().contains("@")) {
            throw new BusinessException("El correo del cliente no es válido.");
        }
    }
}