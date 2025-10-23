package es.etg.dam;

import lombok.Data;

@Data
public class Imagen {

    private final String rutaEntrada;
    private final String rutaSalida;

    public Imagen() {
        String[] imagenes = {"src/main/resources/tigre.jpg", "src/main/resources/tigre.png"};
        this.rutaEntrada = imagenes[0];
        this.rutaSalida = imagenes[1];
    }

}
