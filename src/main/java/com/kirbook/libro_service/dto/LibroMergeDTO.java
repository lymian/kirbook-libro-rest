package com.kirbook.libro_service.dto;

import java.sql.Date;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class LibroMergeDTO {

    @NotBlank(message = "El título no puede estar vacío")
    private String titulo;

    @NotBlank(message = "La sinopsis no puede estar vacía")
    private String sinopsis;

    @NotNull(message = "La fecha de publicación es obligatoria")
    private Date fechaPublicacion;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor que cero")
    private Double precio;

    @PositiveOrZero(message = "El descuento no puede ser negativo")
    private int descuento;

    @Min(value = 0, message = "El stock no puede ser negativo")
    private int stock;

    @NotNull(message = "Debe seleccionar una categoría")
    @Positive(message = "El ID de categoría debe ser válido")
    private Integer idCategoria;

    @NotNull(message = "Debe seleccionar un autor")
    @Positive(message = "El ID de autor debe ser válido")
    private Integer idAutor;
}
