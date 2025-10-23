package com.kirbook.libro_service.exceptions;

public class CategoriaNotFoundException extends RuntimeException {
    public CategoriaNotFoundException(int id) {
        super("Categoría no encontrada con ID: " + id);
    }
}
