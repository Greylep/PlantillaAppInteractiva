package org.example;

import org.example.context.AppContext;
import org.example.context.ContextService; // [!] Importamos el nuevo servicio
import org.example.service.CsvLoaderService;
import org.example.service.PersistenceService;
import java.util.Scanner;

public class Main {

    private static final String STATE_FILE = "app_state.dat";
    private static final String CATALOG_FILE = "catalog.csv";

    // --- Servicios y Contexto ---
    private static PersistenceService persistenceService = new PersistenceService();
    private static CsvLoaderService csvLoaderService = new CsvLoaderService();
    private static AppContext context; // El estado

    // [!] El "cerebro" de la lógica de negocio
    private static ContextService contextService;


    public static void main(String[] args) {

        // --- 2. Cargar Estado ---
        System.out.println("Cargando estado de la aplicación...");
        context = persistenceService.loadState(STATE_FILE);

        // [!] INYECTAMOS el contexto en el servicio de lógica
        contextService = new ContextService(context);

        if (context.getCatalog() == null || context.getCatalog().isEmpty()) {
            System.out.println("Cargando catálogo inicial...");
            context.setCatalog(csvLoaderService.loadCatalog(CATALOG_FILE));
        }

        // --- 3. Bucle Principal Interactivo ---
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== MI APLICACIÓN =====");
            System.out.println("Usuario: " + (context.getCurrentUser() != null ? context.getCurrentUser().getUsername() : "Ninguno"));
            System.out.println("1. Login");
            System.out.println("2. Ver Catálogo");
            System.out.println("3. Comprar Item (ID: 'c001')"); // [!] Ejemplo
            System.out.println("0. Guardar y Salir");
            System.out.print("Elige una opción: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    // La lógica ya no está aquí, ¡llamamos al servicio!
                    handleLogin(scanner);
                    break;
                case "2":
                    showCatalog();
                    break;
                case "3":
                    // La lógica ya no está aquí, ¡llamamos al servicio!
                    contextService.purchaseItem("c001"); // [!] Ejemplo
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }

        // --- 4. Guardar Estado ---
        System.out.println("Guardando estado...");
        persistenceService.saveState(context, STATE_FILE);
        System.out.println("¡Adiós!");
        scanner.close();
    }

    // --- Métodos de Interfaz (Vista) ---

    private static void showCatalog() {
        System.out.println("\n--- Catálogo Disponible ---");
        context.getCatalog().forEach(item -> {
            System.out.printf("ID: %s, Nombre: %s, Precio: %.2f\n",
                    item.getId(), item.getName(), item.getPrice());
        });
    }

    private static void handleLogin(Scanner scanner) {
        System.out.print("Usuario: ");
        String user = scanner.nextLine();
        System.out.print("Contraseña: ");
        String pass = scanner.nextLine();

        // Llamamos al servicio de lógica para que haga el trabajo
        if (contextService.login(user, pass)) {
            System.out.println("¡Login exitoso! Bienvenido, " + user);
        } else {
            System.err.println("Error: Usuario o contraseña incorrectos.");
        }
    }
}