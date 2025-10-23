package com.kirbook.libro_service.config;

import java.sql.Date;
import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.kirbook.libro_service.models.Autor;
import com.kirbook.libro_service.models.Categoria;
import com.kirbook.libro_service.models.Libro;
import com.kirbook.libro_service.repositories.IAutorRepository;
import com.kirbook.libro_service.repositories.ICategoriaRepository;
import com.kirbook.libro_service.repositories.ILibroRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(
            ILibroRepository libroRepository,
            ICategoriaRepository categoriaRepository,
            IAutorRepository autorRepository) {

        return args -> {

            // ✅ Verificar si ya existen datos
            if (autorRepository.count() == 0 && categoriaRepository.count() == 0 && libroRepository.count() == 0) {

                // 🔹 Crear autores
                Autor autor1 = new Autor();
                autor1.setNombre("Gabriel García Márquez");

                Autor autor2 = new Autor();
                autor2.setNombre("Isabel Allende");

                autorRepository.save(autor1);
                autorRepository.save(autor2);

                // 🔹 Crear categorías
                Categoria categoria1 = new Categoria();
                categoria1.setNombre("Realismo Mágico");

                Categoria categoria2 = new Categoria();
                categoria2.setNombre("Ficción Histórica");

                categoriaRepository.save(categoria1);
                categoriaRepository.save(categoria2);

                // 🔹 Crear libros
                Libro libro1 = new Libro();
                libro1.setTitulo("Cien Años de Soledad");
                libro1.setSinopsis("Una obra maestra del realismo mágico.");
                libro1.setFechaPublicacion(Date.valueOf(LocalDate.of(1967, 5, 30)));
                libro1.setPrecio(59.90);
                libro1.setDescuento(10);
                libro1.setStock(50);
                libro1.setAutor(autor1);
                libro1.setEstado(true);
                libro1.setCategoria(categoria1);

                Libro libro2 = new Libro();
                libro2.setTitulo("La Casa de los Espíritus");
                libro2.setSinopsis("Una saga familiar entrelazada con la historia política de Chile.");
                libro2.setFechaPublicacion(Date.valueOf(LocalDate.of(1982, 9, 1)));
                libro2.setPrecio(49.90);
                libro2.setDescuento(15);
                libro2.setStock(40);
                libro2.setEstado(true);
                libro2.setAutor(autor2);
                libro2.setCategoria(categoria2);

                libroRepository.save(libro1);
                libroRepository.save(libro2);

                System.out.println("✅ Datos iniciales cargados correctamente");

            } else {
                System.out.println("⚠️ Los datos ya existen, no se insertaron duplicados.");
            }

        };
    }

}
