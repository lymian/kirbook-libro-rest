package com.kirbook.libro_service.dto;

import java.sql.Date;

import com.kirbook.libro_service.models.Libro;

import lombok.Data;

@Data
public class LibrosResponseDTO {

    private int id;
    private String titulo;
    private String sinopsis;
    private String autor;
    private String categoria;
    private Date fechaPublicacion;
    private Double precio;
    private int descuento;
    private int stock;
    private boolean estado;

    public LibrosResponseDTO(Libro libro) {
        this.id = libro.getId();
        this.titulo = libro.getTitulo();
        this.sinopsis = libro.getSinopsis();
        this.fechaPublicacion = libro.getFechaPublicacion();
        this.precio = libro.getPrecio();
        this.descuento = libro.getDescuento();
        this.stock = libro.getStock();
        this.autor = (libro.getAutor() != null) ? libro.getAutor().getNombre() : null;
        this.categoria = (libro.getCategoria() != null) ? libro.getCategoria().getNombre() : null;
        this.estado = libro.isEstado();
    }
}
