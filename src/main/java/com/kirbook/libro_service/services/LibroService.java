package com.kirbook.libro_service.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.kirbook.libro_service.dto.LibroMergeDTO;
import com.kirbook.libro_service.dto.LibrosResponseDTO;
import com.kirbook.libro_service.exceptions.RecursoNoEncontradoException;
import com.kirbook.libro_service.models.Autor;
import com.kirbook.libro_service.models.Categoria;
import com.kirbook.libro_service.models.Libro;
import com.kirbook.libro_service.repositories.IAutorRepository;
import com.kirbook.libro_service.repositories.ICategoriaRepository;
import com.kirbook.libro_service.repositories.ILibroRepository;

@Service
public class LibroService {

    @Autowired
    private ILibroRepository libroRepository;
    @Autowired
    private IAutorRepository autorRepository;
    @Autowired
    private ICategoriaRepository categoriaRepository;

    public List<LibrosResponseDTO> listarLibros() {
        return libroRepository.findAll()
                .stream()
                .map(LibrosResponseDTO::new)
                .toList();
    }

    public LibrosResponseDTO obtenerLibroPorId(int id) {
        return libroRepository.findById(id)
                .map(LibrosResponseDTO::new)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro no encontrado con ID: " + id));
    }

    public LibrosResponseDTO crearLibro(LibroMergeDTO dto) {

        Autor autor = autorRepository.findById(dto.getIdAutor())
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor no encontrado con ID: " + dto.getIdAutor()));

        Categoria categoria = categoriaRepository.findById(dto.getIdCategoria())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoría no encontrada con ID: " + dto.getIdCategoria()));

        Libro libro = toEntity(dto, autor, categoria);
        libro.setEstado(true);

        Libro libroGuardado = libroRepository.save(libro);
        return new LibrosResponseDTO(libroGuardado);
    }

    public LibrosResponseDTO actualizarLibro(int id, LibroMergeDTO dto) {

        Libro libroExistente = libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro no encontrado con ID: " + id));

        Autor autor = autorRepository.findById(dto.getIdAutor())
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor no encontrado con ID: " + dto.getIdAutor()));

        Categoria categoria = categoriaRepository.findById(dto.getIdCategoria())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoría no encontrada con ID: " + dto.getIdCategoria()));

        Libro libroActualizado = toEntity(dto, autor, categoria);
        libroActualizado.setId(libroExistente.getId());
        libroActualizado.setEstado(libroExistente.isEstado());

        Libro guardado = libroRepository.save(libroActualizado);
        return new LibrosResponseDTO(guardado);
    }

    public LibrosResponseDTO cambiarEstado(boolean estado, int id) {
        Libro libroExistente = libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro no encontrado con ID: " + id));
        libroExistente.setEstado(estado);
        return new LibrosResponseDTO(libroRepository.save(libroExistente));
    }

    public List<LibrosResponseDTO> buscarLibros(String frase) {
        List<Libro> libros = libroRepository.buscarPorTituloOAutor(frase);
        return libros.stream()
                .map(LibrosResponseDTO::new)
                .toList();
    }

    public List<LibrosResponseDTO> obtenerPorCategoria(int idCategoria) {
        List<Libro> libros = libroRepository.findByCategoria_Id(idCategoria);
        return libros.stream()
                .map(LibrosResponseDTO::new)
                .toList();
    }

    public Page<LibrosResponseDTO> listarLibrosPaginado(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Libro> librosPage = libroRepository.findAll(pageable);

        return librosPage.map(LibrosResponseDTO::new);
    }

    private Libro toEntity(LibroMergeDTO dto, Autor autor, Categoria categoria) {
        Libro libro = new Libro();
        libro.setTitulo(dto.getTitulo());
        libro.setSinopsis(dto.getSinopsis());
        libro.setFechaPublicacion(dto.getFechaPublicacion());
        libro.setPrecio(dto.getPrecio());
        libro.setDescuento(dto.getDescuento());
        libro.setStock(dto.getStock());
        libro.setAutor(autor);
        libro.setCategoria(categoria);

        return libro;
    }

    // restar stock
    public void restarStock(int idLibro, int cantidad) {
        Libro libro = libroRepository.findById(idLibro)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro no encontrado con ID: " + idLibro));

        if (libro.getStock() < cantidad) {
            throw new RuntimeException("Stock insuficiente para el libro con ID: " + idLibro);
        }

        libro.setStock(libro.getStock() - cantidad);
        libroRepository.save(libro);
    }

}
