package com.konex.loteria_konex.exception;

/**
 * Excepcion para indicar que un recurso pedido no existe en la base de datos.
 */
public class ResourceNotFoundException extends RuntimeException {
    /**
     * Crea una nueva excepción con un mensaje personalizado.
     * @param message Descripción del error
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
