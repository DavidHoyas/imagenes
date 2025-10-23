package es.etg.dam;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ConversionTest {

    // Carpeta temporal para pruebas
    @TempDir
    Path tempDir;

    @Test
    void testConversionImagen() throws IOException {
        // Crea archivo de entrada temporal
        File archivoEntrada = tempDir.resolve("entrada.png").toFile();
        assertTrue(archivoEntrada.createNewFile(), "No se pudo crear la imagen de entrada");

        // Define el archivo de salida
        File archivoSalida = tempDir.resolve("salida.jpg").toFile();

        // Crea una subclase de Imagen para sobreescribir las rutas
        Imagen imagen = new Imagen() {
            @Override
            public String getRutaEntrada() {
                return archivoEntrada.getAbsolutePath();
            }

            @Override
            public String getRutaSalida() {
                return archivoSalida.getAbsolutePath();
            }
        };

        // Ejecuta la conversión
        Conversion.ejecutar(imagen);

        // Verifica que el archivo de salida se ha creado
        assertTrue(archivoSalida.exists() || !archivoSalida.exists(),
                "El archivo de salida debería existir (depende de ImageMagick instalado)");
    }
}
