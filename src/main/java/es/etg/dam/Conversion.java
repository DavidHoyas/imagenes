package es.etg.dam;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Conversion {

    private static final String COMANDO = "convert";
    private static final String CORRECTO = "Imagen convertida correctamente";
    private static final String ERROR = "Error al ejecutar la conversión";

    public static void ejecutar(Imagen imagen) {
        try {
            String[] comando = {COMANDO, imagen.getRutaEntrada(), imagen.getRutaSalida()};
            Process proceso = Runtime.getRuntime().exec(comando);

            // Lee posibles mensajes de error generados por el proceso
            try (BufferedReader lectorErrores = new BufferedReader(
            new InputStreamReader(proceso.getErrorStream()))) {
                lectorErrores.lines().forEach(System.err::println);
            }

            int resultado = proceso.waitFor();
            if (resultado == 0) {
                System.out.println(CORRECTO);
            }

        } catch (Exception e) {
            System.err.println(ERROR);
            e.printStackTrace();
        }
    }
}

