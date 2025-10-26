package com.kirbook.libro_service.models;

import java.sql.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String titulo;
    private String sinopsis;
    private Date fechaPublicacion;
    private Double precio;
    private boolean estado;
    private int descuento;
    private int stock;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    // constructor con todos los campos menos id
    public Libro(String titulo, String sinopsis, Date fechaPublicacion, Double precio, boolean estado, int descuento,
            int stock, Autor autor, Categoria categoria) {
        this.titulo = titulo;
        this.sinopsis = sinopsis;
        this.fechaPublicacion = fechaPublicacion;
        this.precio = precio;
        this.estado = estado;
        this.descuento = descuento;
        this.stock = stock;
        this.autor = autor;
        this.categoria = categoria;
    }
}
