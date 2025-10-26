package com.kirbook.libro_service.config;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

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

                // crear 5 categorias
                Categoria cat1 = new Categoria("Novela");
                Categoria cat2 = new Categoria("Manga");
                Categoria cat3 = new Categoria("Terror");
                categoriaRepository.saveAll(List.of(cat1, cat2, cat3));

                Autor autor1 = new Autor("Albert Camus");
                Autor autor2 = new Autor("Tatsuki Fujimoto");
                Autor autor3 = new Autor("Sui Ishida");
                Autor autor4 = new Autor("Stephen King");
                autorRepository.saveAll(List.of(autor1, autor2, autor3, autor4));

                // crear 5 libros de Albert Camus estado true, descuento 0, stock 100
                Libro libro1 = new Libro("El extranjero", "Novela filosófica sobre el absurdo de la vida",
                        Date.valueOf(LocalDate.of(1942, 5, 19)), 15.99, true, 0, 100, autor1, cat1);
                Libro libro2 = new Libro("La peste", "Novela alegórica sobre la resistencia humana ante la adversidad",
                        Date.valueOf(LocalDate.of(1947, 6, 10)), 18.99, true, 0, 100, autor1, cat1);
                Libro libro3 = new Libro("El mito de Sísifo", "Ensayo sobre el absurdo y la búsqueda de sentido",
                        Date.valueOf(LocalDate.of(1942, 5, 19)), 12.99, true, 0, 100, autor1, cat1);
                Libro libro4 = new Libro("El hombre rebelde", "Ensayo sobre la rebelión y la libertad",
                        Date.valueOf(LocalDate.of(1951, 6, 10)), 14.99, true, 0, 100, autor1, cat1);
                Libro libro5 = new Libro("La caída", "Novela sobre la culpa y la redención",
                        Date.valueOf(LocalDate.of(1956, 6, 10)), 16.99, true, 0, 100, autor1, cat1);
                libroRepository.saveAll(List.of(libro1, libro2, libro3, libro4, libro5));

                for (int i = 1; i <= 5; i++) {
                    Libro manga1 = new Libro("Chainsaw Man Vol. " + i, "Manga de acción y horror, volumen " + i,
                            Date.valueOf(LocalDate.of(2018 + i, 12, 4)), 9.99 + i, true, 0, 100, autor2, cat2);
                    libroRepository.save(manga1);
                }

                for (int i = 1; i <= 5; i++) {
                    Libro manga2 = new Libro("Tokyo Ghoul Vol. " + i, "Manga de horror y acción, volumen " + i,
                            Date.valueOf(LocalDate.of(2014 + i, 7, 4)), 8.99 + i, true, 0, 100, autor3, cat2);
                    libroRepository.save(manga2);
                }

                Libro libro6 = new Libro("It", "Novela de terror sobre un ser maligno que aterroriza a niños",
                        Date.valueOf(LocalDate.of(1986, 9, 15)), 20.99, true, 0, 100, autor4, cat3);
                libroRepository.save(libro6);
                Libro libro7 = new Libro("El resplandor", "Novela de terror psicológico sobre un hotel embrujado",
                        Date.valueOf(LocalDate.of(1977, 1, 28)), 19.99, true, 0, 100, autor4, cat3);
                libroRepository.save(libro7);
                Libro libro8 = new Libro("Carrie", "Novela de terror sobre una adolescente con poderes telequinéticos",
                        Date.valueOf(LocalDate.of(1974, 4, 5)), 14.99, true, 0, 100, autor4, cat3);
                libroRepository.save(libro8);
                Libro libro9 = new Libro("Cementerio de animales",
                        "Novela de terror sobre un cementerio con poderes oscuros",
                        Date.valueOf(LocalDate.of(1983, 11, 14)), 16.99, true, 0, 100, autor4, cat3);
                libroRepository.save(libro9);
                Libro libro10 = new Libro("Misery", "Novela de suspense sobre un escritor secuestrado por una fanática",
                        Date.valueOf(LocalDate.of(1987, 6, 8)), 15.99, true, 0, 100, autor4, cat3);
                libroRepository.save(libro10);

                System.out.println("✅ Datos iniciales cargados correctamente");

            } else {
                System.out.println("⚠️ Los datos ya existen, no se insertaron duplicados.");
            }

        };
    }

}
