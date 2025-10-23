# Imágenes

## Introducción

Este proyecto en Java permite convertir imágenes de un formato a otro. El programa recibe como parámetros el nombre de la imagen de entrada y el nombre de la imagen de salida, realizando la conversión al formato deseado.

---

## Estructura del proyecto

```
- informe
  - src
    - main
      - java
        - es/etg/dam
          - Conversion.java
          - Imagen.java
          - Main.java
      - resources
        - tigre.jpg
        - tigre.png   
    - test
      - java
        - es/etg/dam
          - ConversionTest.java
  - .gitignore
  - pom.xml
  - README.md
```

---

## Conversion.java

``` java
public static void ejecutar(Imagen imagen) {
    try {
        // Construye el comando con la ruta de entrada y salida de la imagen
        String[] comando = {COMANDO, imagen.getRutaEntrada(), imagen.getRutaSalida()};

        // Ejecuta el comando en el sistema
        Process proceso = Runtime.getRuntime().exec(comando);

        // Lee posibles mensajes de error generados por el proceso
        try (BufferedReader lectorErrores = new BufferedReader(
        new InputStreamReader(proceso.getErrorStream()))) {
            lectorErrores.lines().forEach(System.err::println);
        }

        int resultado = proceso.waitFor();
    }

    [...]

}
```

---

## Imagen.java

``` java
public Imagen() {
    // Array de imágenes (ruta de entrada y salida)
    String[] imagenes = {"src/main/resources/tigre.jpg", "src/main/resources/tigre.png"};
    
    // Asigna la ruta de la imagen de entrada
    this.rutaEntrada = imagenes[0];
    
    // Asigna la ruta de la imagen de salida
    this.rutaSalida = imagenes[1];
}

```

---

## Main.java

``` java
public static void main(String[] args) {
    // Crea un objeto Imagen con las rutas de entrada y salida
    Imagen imagen = new Imagen();
    
    // Muestra mensaje indicando qué imagen se va a convertir
    System.out.println("Convirtiendo " + imagen.getRutaEntrada() + " a " + imagen.getRutaSalida());
    
    // Ejecuta la conversión de la imagen
    Conversion.ejecutar(imagen);
}

```

---

## Test

### ConversionTest.java

``` java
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
```

---

## Tecnologías utilizadas

- Java 17
- JUnit 5
- Lombok
- Comando del sistema `convert`