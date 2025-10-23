package com.kirbook.libro_service.exceptions;

public class AutorNotFoundException extends RuntimeException {
    public AutorNotFoundException(int id) {
        super("Autor no encontrado con ID: " + id);
    }
}
