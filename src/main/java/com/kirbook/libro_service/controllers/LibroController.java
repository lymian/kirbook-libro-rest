package com.kirbook.libro_service.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kirbook.auth.ValidateTokenResponse;
import com.kirbook.libro_service.dto.LibroMergeDTO;
import com.kirbook.libro_service.dto.LibrosResponseDTO;
import com.kirbook.libro_service.services.LibroService;
import com.kirbook.libro_service.soap.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/libros")
@CrossOrigin(origins = "*")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @Autowired
    private AuthService authService;

    @GetMapping("/listar")
    public ResponseEntity<?> listarLibros() {
        if (libroService.listarLibros().isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(libroService.listarLibros());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable int id) {
        LibrosResponseDTO dto = libroService.obtenerLibroPorId(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/crear")
    public ResponseEntity<?> crearLibro(
            @RequestHeader("Authorization") String authorizationHeader,
            @Valid @RequestBody LibroMergeDTO dto) {

        try {
            // Extraer el token del header
            if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Token no proporcionado o inválido");
            }

            String token = authorizationHeader.substring(7);

            // Llamar al servicio SOAP para validar el token
            ValidateTokenResponse response = authService.validarToken(token);

            // Verificar si el token es válido
            if (!response.isValid()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Token inválido o expirado");
            }

            // Verificar rol
            String rol = response.getRol();
            if (!"ROLE_ADMIN".equalsIgnoreCase(rol)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Solo los usuarios con rol ADMIN pueden registrar libros");
            }

            // Crear el libro si el usuario tiene rol ADMIN
            LibrosResponseDTO creado = libroService.crearLibro(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al crear el libro: " + e.getMessage());
        }
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizarLibro(
            @RequestHeader("Authorization") String authorizationHeader,
            @PathVariable int id,
            @Valid @RequestBody LibroMergeDTO dto) {

        try {
            if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Token no proporcionado o inválido");
            }

            String token = authorizationHeader.substring(7);
            ValidateTokenResponse response = authService.validarToken(token);

            if (!response.isValid()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Token inválido o expirado");
            }

            if (!"ROLE_ADMIN".equalsIgnoreCase(response.getRol())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Solo los usuarios con rol ADMIN pueden actualizar libros");
            }

            LibrosResponseDTO actualizado = libroService.actualizarLibro(id, dto);
            return ResponseEntity.ok(actualizado);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al actualizar el libro: " + e.getMessage());
        }
    }

    // Cambiar estado también protegido
    @PatchMapping("/cambiar-estado/{id}")
    public ResponseEntity<?> cambiarEstado(
            @RequestHeader("Authorization") String authorizationHeader,
            @PathVariable int id,
            @RequestParam boolean estado) {

        try {
            if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Token no proporcionado o inválido");
            }

            String token = authorizationHeader.substring(7);
            ValidateTokenResponse response = authService.validarToken(token);

            if (!response.isValid()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Token inválido o expirado");
            }

            if (!"ROLE_ADMIN".equalsIgnoreCase(response.getRol())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Solo los usuarios con rol ADMIN pueden cambiar el estado de libros");
            }

            LibrosResponseDTO cambiado = libroService.cambiarEstado(estado, id);
            return ResponseEntity.ok(cambiado);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al cambiar el estado: " + e.getMessage());
        }
    }

    @GetMapping("/buscar")
    public ResponseEntity<?> buscarLibros(@RequestParam("frase") String frase) {
        var encontrados = libroService.buscarLibros(frase);
        if (encontrados.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(encontrados);
    }

    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<?> obtenerPorCategoria(@PathVariable int idCategoria) {
        var lista = libroService.obtenerPorCategoria(idCategoria);
        if (lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/listar/paginado")
    public ResponseEntity<Page<LibrosResponseDTO>> listarLibrosPaginado(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<LibrosResponseDTO> pageResult = libroService.listarLibrosPaginado(page, size);
        if (pageResult.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(pageResult);
    }

    // restar stock
    @PutMapping("/restar-stock/{idLibro}/{cantidad}")
    public ResponseEntity<?> restarStock(
            @PathVariable int idLibro,
            @PathVariable int cantidad) {
        try {
            libroService.restarStock(idLibro, cantidad);
            return ResponseEntity.ok().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

}