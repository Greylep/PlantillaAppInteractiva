package org.example.context;

import lombok.Getter;
import lombok.Setter;
import org.example.model.CatalogItem; // [!] Cambia si renombraste
import org.example.model.UserData;    // [!] Cambia si renombraste

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * PLANTILLA - El "Contexto" de la Aplicación.
 * Esta es nuestra "Base de Datos en Memoria". Es un solo objeto
 * que contiene TODAS las listas de datos que la app necesita.
 *
 * [!] ¡CLAVE! También debe implementar 'Serializable' para que
 * podamos guardar TODO el estado de la app de golpe.
 *
 */
@Getter
@Setter
public class AppContext implements Serializable {

    private static final long serialVersionUID = 100L;

    // [!] EDITA ESTO: Estas son las listas que tu app usará

    /** Lista de datos estáticos (Catálogo), cargados de CSV */
    private List<CatalogItem> catalog;

    /** Lista de datos dinámicos (Usuarios), cargados de .dat */
    private List<UserData> users;

    /** El estado "actual" (ej. quién está logueado) */
    private UserData currentUser;

    /**
     * Constructor.
     * ¡CLAVE! Siempre inicializa tus listas para evitar
     * NullPointerException más tarde.
     */
    public AppContext() {
        this.catalog = new ArrayList<>();
        this.users = new ArrayList<>();
        this.currentUser = null; // Nadie está logueado al inicio
    }
}