package com.kirbook.libro_service.exceptions;

public class LibroNotFoundException extends RuntimeException {
    public LibroNotFoundException(int id) {
        super("Libro no encontrado con ID: " + id);
    }
}
