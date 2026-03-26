package com.example.usuarioSistema.controller;

import com.example.usuarioSistema.model.Usuario;
import com.example.usuarioSistema.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    // Inyección de dependencias: el controlador necesita del servicio para funcionar
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * CREATE - POST: Se usa para enviar y crear nuevos datos.
     * @RequestBody indica que los datos del libro vendrán en el cuerpo de la petición (en formato JSON).
     */
    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return usuarioService.guardarUsuario(usuario);
    }

    /**
     * READ ALL - GET: Se usa para solicitar información.
     */
    @GetMapping
    public List<Usuario> listarTodos() {
        return usuarioService.obtenerTodos();
    }

    /**
     * READ BY ID - GET: Solicita información de un elemento específico.
     * @PathVariable captura el número que venga en la URL (ejemplo: /api/libros/1 captura el 1).
     * ResponseEntity permite controlar el código de estado HTTP (200 OK, 404 Not Found, etc.).
     */
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerUsuarioPorId(@PathVariable Long id) {
        Optional<Usuario> usuario = usuarioService.obtenerPorId(id);
        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get()); // Retorna HTTP 200 con el libro
        } else {
            return ResponseEntity.notFound().build(); // Retorna HTTP 404 si no existe
        }
    }

    /**
     * UPDATE - PUT: Se usa para actualizar un registro completo.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id, @RequestBody Usuario detallesUsuario) {
        Usuario usuarioActualizado = usuarioService.actualizarUsuario(id, detallesUsuario);
        if (usuarioActualizado != null) {
            return ResponseEntity.ok(usuarioActualizado); // Retorna HTTP 200 con los nuevos datos
        } else {
            return ResponseEntity.notFound().build(); // Retorna HTTP 404
        }
    }

    /**
     * DELETE - DELETE: Se usa para eliminar un registro.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        boolean eliminado = usuarioService.eliminarUsuario(id);
        if (eliminado) {
            return ResponseEntity.noContent().build(); // Retorna HTTP 204 (Éxito sin contenido)
        } else {
            return ResponseEntity.notFound().build(); // Retorna HTTP 404
        }
    }
    
}
