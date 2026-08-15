package clases;

public class TestPlato {

    public static void main(String[] args) {

        // Declarar e instanciar tres objetos de tipo Plato
        Plato platoA = new Plato();
        Plato platoB = new Plato();
        Plato platoC = new Plato();

        // Mostrar valores predeterminados
        System.out.println("VALORES PREDETERMINADOS");
        System.out.println();

        mostrarPlato("Plato A", platoA);
        mostrarPlato("Plato B", platoB);
        mostrarPlato("Plato C", platoC);

        // Modificar los atributos del plato A
        platoA.nombre = "Locro de papa";
        platoA.tipo = "Entrada";
        platoA.precio = 4.50f;
        platoA.disponible = true;

        // Modificar los atributos del plato B
        platoB.nombre = "Fritada con mote";
        platoB.tipo = "Plato fuerte";
        platoB.precio = 8.75f;
        platoB.disponible = true;

        // Modificar los atributos del plato C
        platoC.nombre = "Tres leches";
        platoC.tipo = "Postre";
        platoC.precio = 3.25f;
        platoC.disponible = false;

        // Mostrar valores modificados
        System.out.println("VALORES MODIFICADOS");
        System.out.println();

        mostrarPlato("Plato A", platoA);
        mostrarPlato("Plato B", platoB);
        mostrarPlato("Plato C", platoC);
    }

    public static void mostrarPlato(String titulo, Plato plato) {

        System.out.println(titulo);
        System.out.println("Nombre: " + plato.nombre);
        System.out.println("Tipo: " + plato.tipo);
        System.out.println("Precio: $" + plato.precio);
        System.out.println("Disponible: " + plato.disponible);
        System.out.println();
    }
}