package es.etg.dam;

public class Main {
    public static void main(String[] args) throws Exception, InterruptedException{

        Imagen imagen = new Imagen();
        System.out.println("Convirtiendo " + imagen.getRutaEntrada() + " a " + imagen.getRutaSalida());
        Conversion.ejecutar(imagen);
    }
}
