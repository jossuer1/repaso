/*
PARTE 2
Tarea: Práctica de Programación Orientada a Objetos – Métodos Propios y
Validaciones
Contexto:
La empresa tecnológica juvenil está desarrollando una aplicación llamada *“BeatConnect”*,
una red social para artistas, músicos y creadores de contenido. Tu tarea será diseñar un
programa en Java aplicando los principios de la Programación Orientada a Objetos: clases,
encapsulamiento, constructores, métodos propios, uso de Scanner y validaciones.
Objetivo General
Aplicar los conceptos de encapsulamiento, creación de objetos, uso de getters y setters,
validación de datos y métodos personalizados para simular un sistema que gestione artistas
y sus canciones.

Parte 1 – Creación de clases con encapsulamiento
1. Crear dos clases: `Artista` y `Cancion`, cada una en paquetes diferentes.
2. Los atributos deben ser **privados** y definirse según su naturaleza.

 - `Artista`: nombre, género, seguidores.
 - `Cancion`: título, duración, reproducciones.

3. Crear constructores (vacío y con parámetros), además de **getters y setters**.

4. Validar en los setters que los valores no sean vacíos ni negativos.
Preguntas:
• ¿Por qué los atributos deben ser privados?
• ¿Qué pasa si se intenta asignar un valor vacío o negativo sin validarlo?
• ¿Qué ventajas ofrece el uso de getters y setters?

Parte 2 – Métodos propios
1. Crear un método `ganarSeguidores(int cantidad)` en la clase `Artista` que sume seguidores solo si la cantidad es positiva.
2. Crear un método `reproducir()` en `Cancion` que aumente en uno las reproducciones.
3. Crear un método `mostrarPerfil()` que muestre toda la información del artista.
Reflexiona:
• ¿Por qué es mejor crear un método propio en lugar de modificar el atributo desde otra
clase?
• ¿Cómo mejorarías el método si el programa crece (más atributos o validaciones)?

Parte 3 – Uso de constructores y Scanner
1. En la clase principal (`Main`), crea un objeto `Artista` usando el constructor con parámetros.
2. Crea otro usando el constructor vacío y asigna valores mediante Scanner y los setters.
3. Valida que el usuario no deje los campos vacíos.
4. Aplica **buenas prácticas con Scanner**:
 - Cerrar el Scanner al final.
 - Usar `nextLine()` para cadenas.
 - Mostrar mensajes claros al usuario.
 - Validar tipo de dato antes de asignarlo.

Parte 4 – Creación de menú con métodos propios
1. Implementa un menú con opciones para:
 - Registrar un artista.
 - Registrar una canción.
 - Aumentar seguidores.
 - Reproducir una canción.
 - Mostrar información general.
2. Utiliza un bucle y estructura switch o if para manejar las opciones.
3. Aplica getters, setters y métodos propios dentro del menú.
Preguntas finales:
• ¿Qué sucede si intentas acceder a un atributo privado desde otra clase sin usar su getter?
• ¿Por qué el menú es útil cuando el programa puede crecer?
• ¿Qué problemas podrían aparecer si no validas los datos ingresados por el usuario?

Parte 5 – UML y análisis
1. Dibuja el diagrama UML de las clases `Artista` y `Cancion`.
2. Indica la relación entre ambas (por ejemplo, un artista puede tener varias canciones).
3. Señala visibilidad de atributos y métodos (+ público, - privado).
Evaluación sugerida

✔ Encapsulamiento correcto de atributos.
✔ Uso adecuado de getters y setters.
✔ Aplicación de constructores.
✔ Validaciones con Scanner.
✔ Creación y uso de métodos propios.
✔ Estructura ordenada y comentada del código.
✔ Menú funcional y validado.
*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Artista artista = null;
        Cancion cancion = null;
        int opcion;

        do {
            System.out.println("\n------ MENU------");
            System.out.println("1. Registrar un artista");
            System.out.println("2. Registrar una canción");
            System.out.println("3. Aumentar seguidores");
            System.out.println("4. Reproducir una canción");
            System.out.println("5. Mostrar información general");
            System.out.println("6. Salir");
            System.out.print("Elija una opción: ");

            // Validar que se ingrese un número
            while (!input.hasNextInt()) {
                System.out.println("Debe ingresar un número válido.");
                input.next(); // limpiar entrada incorrecta
                System.out.print("Elija una opción: ");
            }
            opcion = input.nextInt();
            input.nextLine(); // limpiar el salto de línea

            switch (opcion) {
                case 1:
                    artista = new Artista();
                    System.out.print("Nombre del artista: ");
                    String nombre = input.nextLine();
                    artista.setNombre(nombre);

                    System.out.print("Género musical: ");
                    String genero = input.nextLine();
                    artista.setGenero(genero);

                    System.out.print("Seguidores iniciales: ");
                    while (!input.hasNextInt()) {
                        System.out.println("Ingrese un número válido.");
                        input.next();
                    }
                    int seguidores = input.nextInt();
                    input.nextLine(); // limpiar
                    artista.setSeguidores(seguidores);
                    System.out.println("✅ Artista registrado con éxito.");
                    break;

                case 2:
                    cancion = new Cancion();
                    System.out.print("Título de la canción: ");
                    String titulo = input.nextLine();
                    // puedes agregar validación si está vacío
                    System.out.print("Duración (en segundos): ");
                    while (!input.hasNextInt()) {
                        System.out.println("Ingrese un número válido.");
                        input.next();
                    }
                    int duracion = input.nextInt();
                    input.nextLine(); // limpiar salto

                    cancion = new Cancion(titulo, duracion, 0);
                    System.out.println("Canción registrada correctamente.");
                    break;

                case 3:
                    if (artista != null) {
                        System.out.print("¿Cuántos seguidores ganó?: ");
                        while (!input.hasNextInt()) {
                            System.out.println("Ingrese un número válido.");
                            input.next();
                        }
                        int cantidad = input.nextInt();
                        input.nextLine();
                        artista.ganarSeguidores(cantidad);
                    } else {
                        System.out.println("Primero debe registrar un artista.");
                    }
                    break;

                case 4:
                    if (cancion != null) {
                        cancion.reproducir();
                        System.out.println("Se reprodujo la canción una vez más.");
                    } else {
                        System.out.println("Primero debe registrar una canción.");
                    }
                    break;

                case 5:
                    System.out.println("\n---- Información General ----");
                    if (cancion != null) {
                        System.out.println("Canción: " + cancion.getTitulo() +
                                " | Duración: " + cancion.getDuracion() + "s" +
                                " | Reproducciones: " + cancion.getReproducciones());
                    } else {
                        System.out.println("No hay canción registrada.");
                    }

                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
                    break;
            }

        } while (opcion != 6);

        input.close();
    }
}