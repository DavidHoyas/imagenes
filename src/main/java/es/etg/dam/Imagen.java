package es.etg.dam;

import lombok.Data;

@Data
public class Imagen {

    private final String rutaEntrada;
    private final String rutaSalida;

    public Imagen() {
        String[] imagenes = {"src/main/resources/tigre.jpg", "src/main/resources/tigre.png"};
        // Asigna la ruta de la imagen de entrada
        this.rutaEntrada = imagenes[0];
        // Asigna la ruta de la imagen de salida
        this.rutaSalida = imagenes[1];
    }

}
