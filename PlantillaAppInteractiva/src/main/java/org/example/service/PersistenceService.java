package org.example.service;

import org.example.context.AppContext;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * PLANTILLA - Servicio de PERSISTENCIA.
 * Se encarga de GUARDAR y CARGAR el estado completo de la aplicación
 * (el objeto AppContext) usando Serialización de Objetos.
 * [cite: 294-296, 299]
 */
public class PersistenceService {
    private static final Logger LOGGER = Logger.getLogger(PersistenceService.class.getName());

    /**
     * Guarda TODO el objeto AppContext en un archivo binario (.dat).
     * [cite: 309-312]
     * @param context El objeto AppContext que contiene el estado actual.
     * @param filePath La ruta al archivo (ej. "estado.dat").
     */
    public void saveState(AppContext context, String filePath) {
        // Usamos try-with-resources para que el stream se cierre solo
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {

            // ¡Esta es la línea mágica! Guarda el objeto entero
            oos.writeObject(context);

            LOGGER.info("Estado guardado exitosamente en: " + filePath);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error al guardar el estado: " + filePath, e);
        }
    }

    /**
     * Carga el objeto AppContext desde un archivo binario (.dat).
     * Si el archivo no existe (primera ejecución), devuelve un AppContext nuevo.
     * [cite: 316-322]
     * @param filePath La ruta al archivo (ej. "estado.dat").
     * @return El AppContext cargado (o uno nuevo).
     */
    public AppContext loadState(String filePath) {
        File file = new File(filePath);

        // Comprobamos si el archivo de guardado existe
        if (!file.exists()) {
            LOGGER.warning("Archivo de estado no encontrado, creando contexto nuevo: " + filePath);
            // Si no existe (primera vez que se usa la app), devuelve un contexto vacío
            return new AppContext();
        }

        // Si existe, intentamos leerlo
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {

            // ¡Esta es la línea mágica! Lee el objeto entero
            AppContext context = (AppContext) ois.readObject();

            LOGGER.info("Estado cargado exitosamente desde: " + filePath);
            return context;
        } catch (IOException | ClassNotFoundException e) {
            // Si el archivo está corrupto o la clase cambió (falla el serialVersionUID)
            LOGGER.log(Level.SEVERE, "Error al cargar el estado (archivo corrupto?): " + filePath, e);
            // Devuelve un contexto vacío para evitar un crash
            return new AppContext();
        }
    }
}