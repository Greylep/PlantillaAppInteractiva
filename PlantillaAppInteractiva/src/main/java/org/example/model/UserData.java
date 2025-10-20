package org.example.model;

import lombok.Data;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * PLANTILLA - POJO para datos "dinámicos" (ej. un usuario).
 * Estos son los datos que CAMBIARÁN durante el uso de la app.
 *
 * [!] ¡CLAVE! Debe implementar 'Serializable' para que podamos
 * guardarlo en un archivo .dat con ObjectOutputStream.
 *
 *
 * [!] EDITA ESTO:
 * - Cambia el nombre de la clase (ej. "Usuario", "Cliente")
 * - Añade los campos que necesites.
 */
@Data
public class UserData implements Serializable {

    /**
     * serialVersionUID es un ID de versión para la serialización.
     * Es una buena práctica tenerlo para evitar errores si
     * cambias la clase más adelante.
     */
    private static final long serialVersionUID = 1L; // Buena práctica

    // [!] EDITA ESTOS CAMPOS
    private String username;
    private String password;
    // Ejemplo de datos que cambian:
    private List<String> purchasedItemIds = new ArrayList<>();
}