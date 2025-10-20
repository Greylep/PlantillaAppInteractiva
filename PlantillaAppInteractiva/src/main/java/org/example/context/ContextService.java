package org.example.context;

import org.example.context.AppContext;
import org.example.model.CatalogItem; // [!] Cambia si renombraste
import org.example.model.UserData;    // [!] Cambia si renombraste

/**
 * PLANTILLA - Servicio de LÓGICA DE NEGOCIO (Controlador).
 * Este es el "cerebro" interactivo de la aplicación.
 *
 * NO lee ni escribe en archivos. Solo opera sobre los
 * datos que ya están cargados en el 'AppContext'.
 *
 * Contiene métodos como 'login()', 'comprarItem()', 'registrarUsuario()', etc.
 */
public class ContextService { // --- INICIO DE LA CLASE ---

    // Guarda una referencia al estado global de la app
    private final AppContext context;

    /**
     * Constructor. Requiere el AppContext para poder operar sobre él.
     */
    public ContextService(AppContext context) { // --- INICIO DEL CONSTRUCTOR ---
        this.context = context;
    } // --- FIN DEL CONSTRUCTOR ---

    // --- MÉTODOS DE LÓGICA DE NEGOCIO ---

    /**
     * [!] EJEMPLO: Intenta loguear a un usuario.
     * Devuelve true si tiene éxito, false si no.
     */
    public boolean login(String username, String password) { // --- INICIO DEL MÉTODO login ---
        // Usa un Stream/lambda para buscar al usuario
        UserData user = context.getUsers().stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null); // Devuelve null si no se encuentra

        if (user != null) {
            context.setCurrentUser(user); // ¡Guarda el usuario logueado en el contexto!
            return true;
        }
        return false;
    } // --- FIN DEL MÉTODO login ---

    /**
     * [!] EJEMPLO: Cierra la sesión del usuario actual.
     */
    public void logout() { // --- INICIO DEL MÉTODO logout ---
        context.setCurrentUser(null);
    } // --- FIN DEL MÉTODO logout ---

    /**
     * [!] EJEMPLO: Lógica para "comprar" un item.
     * Modifica el estado del AppContext.
     */
    public boolean purchaseItem(String itemId) { // --- INICIO DEL MÉTODO purchaseItem ---
        UserData currentUser = context.getCurrentUser();
        if (currentUser == null) {
            System.err.println("Error: Nadie está logueado.");
            return false;
        }

        // Busca el item en el catálogo
        CatalogItem itemToBuy = context.getCatalog().stream()
                .filter(item -> item.getId().equals(itemId))
                .findFirst()
                .orElse(null);

        if (itemToBuy == null) {
            System.err.println("Error: El item no existe.");
            return false;
        }

        // [!] Lógica de negocio: Añade el ID del item al usuario
        // Comprueba si ya lo tiene
        if (currentUser.getPurchasedItemIds().contains(itemId)) {
            System.err.println("Error: Ya posees este item.");
            return false;
        }

        currentUser.getPurchasedItemIds().add(itemId);
        System.out.println("¡" + itemToBuy.getName() + " comprado exitosamente!");

        // ¡IMPORTANTE! El 'context' ha sido modificado.
        // Cuando el programa se cierre, PersistenceService guardará
        // este 'context' modificado.
        return true;
    } // --- FIN DEL MÉTODO purchaseItem ---

} // --- FIN DE LA CLASE ---