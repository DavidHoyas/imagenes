package es.etg.dam;

public class Main {
    public static void main(String[] args) {

        // Crea un objeto Imagen con las rutas de entrada y salida
        Imagen imagen = new Imagen();
        System.out.println("Convirtiendo " + imagen.getRutaEntrada() + " a " + imagen.getRutaSalida());
        Conversion.ejecutar(imagen);
    }
}
