package com.example.usuarioSistema.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Usuario {
     /**
     * @Id indica que esta variable será la clave primaria (identificador único) de la tabla.
     * @GeneratedValue indica que la base de datos asignará este número automáticamente de forma secuencial.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Columnas normales de la tabla
    private String rut;
    private String nombreCompleto;
    private String correo;
    
}
