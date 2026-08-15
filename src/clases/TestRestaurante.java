package clases;

public class TestRestaurante {

    public static void main(String[] args) {

        // Instanciar dos restaurantes
        Restaurante rest1 = new Restaurante();
        Restaurante rest2 = new Restaurante();

        // Mostrar los valores predeterminados
        System.out.println("VALORES PREDETERMINADOS");
        System.out.println();

        System.out.println("Restaurante 1");
        System.out.println("Nombre: " + rest1.nombre);
        System.out.println("Dirección: " + rest1.direccion);
        System.out.println("Calificación: " + rest1.calificacion);

        System.out.println();

        System.out.println("Restaurante 2");
        System.out.println("Nombre: " + rest2.nombre);
        System.out.println("Dirección: " + rest2.direccion);
        System.out.println("Calificación: " + rest2.calificacion);

        // Modificar los atributos
        rest1.nombre = "Los Hornados de Quito";
        rest1.direccion = "Avenida América, Quito";
        rest1.calificacion = 4.7f;

        rest2.nombre = "La Casa de la Lasaña";
        rest2.direccion = "Avenida Occidental, Quito";
        rest2.calificacion = 4.5f;

        // Mostrar los valores modificados
        System.out.println();
        System.out.println("VALORES MODIFICADOS");
        System.out.println();

        System.out.println("Restaurante 1");
        System.out.println("Nombre: " + rest1.nombre);
        System.out.println("Dirección: " + rest1.direccion);
        System.out.println("Calificación: " + rest1.calificacion);

        System.out.println();

        System.out.println("Restaurante 2");
        System.out.println("Nombre: " + rest2.nombre);
        System.out.println("Dirección: " + rest2.direccion);
        System.out.println("Calificación: " + rest2.calificacion);
    }
}