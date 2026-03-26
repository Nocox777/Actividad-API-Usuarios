package com.example.usuarioSistema.service;

import com.example.usuarioSistema.model.Usuario;
import org.springframework.boot.SpringApplication;
import com.example.usuarioSistema.repository.UsuarioRepository;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
@Service
public class UsuarioService {

// Se declara el repositorio para poder usar las funciones de la base de datos.
    private final UsuarioRepository usuarioRepository;

 // Constructor para inyectar la dependencia del repositorio.
 
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * CREATE (Crear): Guarda un nuevo libro en la base de datos.
     */
    public Usuario guardarUsuario(Usuario usuario) {
        // El método save() es provisto automáticamente por JpaRepository
        return usuarioRepository.save(usuario);
    }

    /**
     * READ (Leer todos): Obtiene una lista con todos los libros guardados.
     */
    public List<Usuario> obtenerTodos() {
        // El método findAll() trae todos los registros de la tabla
        return usuarioRepository.findAll();
    }

    /**
     * READ (Leer por ID): Busca un libro específico usando su identificador.
     * Devuelve un Optional porque el libro podría no existir.
     */
    public Optional<Usuario> obtenerPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    /**
     * UPDATE (Actualizar): Reemplaza los datos de un libro existente.
     */
    public Usuario actualizarUsuario(Long id, Usuario detallesUsuario) {
        // Primero verificamos si el libro existe en la base de datos
        Optional<Usuario> usuarioExistente = usuarioRepository.findById(id);
        
        if (usuarioExistente.isPresent()) {
            // Obtenemos el libro real de la base de datos
            Usuario usuarioAActualizar = usuarioExistente.get();
            // Actualizamos sus datos con los nuevos datos recibidos
            usuarioAActualizar.setRut(detallesUsuario.getRut());
            usuarioAActualizar.setNombreCompleto(detallesUsuario.getNombreCompleto());
            usuarioAActualizar.setCorreo(detallesUsuario.getCorreo());
            // Guardamos los cambios
            return usuarioRepository.save(usuarioAActualizar);
        } else {
            // Si no existe, retornamos nulo o podríamos lanzar un error
            return null; 
        }
    }

    /**
     * DELETE (Eliminar): Borra un libro de la base de datos usando su ID.
     */
    public boolean eliminarUsuario(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }


}
