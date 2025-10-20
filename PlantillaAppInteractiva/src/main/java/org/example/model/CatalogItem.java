package org.example.model;

import lombok.Data;
import java.io.Serializable;

/**
 * PLANTILLA - POJO para datos "estáticos" (ej. un catálogo de productos).
 * Estos datos se cargan desde un CSV y (generalmente) no cambian.
 *
 * [!] También debe ser Serializable, porque vivirá dentro de
 * nuestro AppContext, y AppContext será serializado.
 *
 *
 * [!] EDITA ESTO:
 * - Cambia el nombre de la clase (ej. "Juego", "Producto")
 * - Añade los campos de tu catálogo.
 */
@Data
public class CatalogItem implements Serializable {

    private static final long serialVersionUID = 2L; // Buena práctica

    // [!] EDITA ESTOS CAMPOS
    private String id;
    private String name;
    private double price;
    // ...
}