package org.example.service;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.example.model.CatalogItem; // [!] CAMBIA ESTO
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * PLANTILLA - Servicio de CARGA INICIAL (Solo lectura).
 * Se usa la primera vez que la app se ejecuta para cargar
 * datos estáticos (como un catálogo) desde un CSV.
 * [cite: 350-355]
 */
public class CsvLoaderService {
    private static final Logger LOGGER = Logger.getLogger(CsvLoaderService.class.getName());

    /**
     * Carga el catálogo de items desde un CSV.
     */
    public List<CatalogItem> loadCatalog(String filePath) {
        // [!] EDITA ESTO: Configura el formato de tu CSV
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDelimiter(';')
                .setHeader("id", "name", "price") // Define los encabezados
                .setSkipHeaderRecord(true)      // Salta la primera línea
                .build();

        try (Reader reader = new FileReader(filePath);
             CSVParser parser = new CSVParser(reader, format)) {

            return parser.stream()
                    .map(record -> {
                        // [!] EDITA ESTO: Mapea las columnas a tu POJO
                        CatalogItem item = new CatalogItem();
                        item.setId(record.get("id"));
                        item.setName(record.get("name"));
                        item.setPrice(Double.parseDouble(record.get("price")));
                        return item;
                    })
                    .collect(Collectors.toList());

        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error al leer CSV del catálogo: " + filePath, e);
            return new ArrayList<>();
        }
    }
}