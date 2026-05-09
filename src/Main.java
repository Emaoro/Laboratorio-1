public class Main {

    public static void main(String[] args) {

        HashTable tabla = new HashTable(10);

        tabla.insertar("Hola", "Valor 1");

        tabla.insertar("Juan", "Valor 2");

        tabla.insertar("Pedro", "Valor 3");

        tabla.insertar("Maria", "Valor 4");

        tabla.insertar("Jose", "Valor 5");

        tabla.insertar("Luis", "Valor 6");

        tabla.insertar("Carlos", "Valor 7");

        tabla.insertar("Miguel", "Valor 8");

        tabla.insertar("Ana", "Valor 9");

        tabla.insertar("Sofia", "Valor 10");

        // TABLA LLENA
        tabla.insertar("Extra", "Valor 11");

        // MOSTRAR TABLA
        tabla.mostrar();

        // BUSCAR
        tabla.buscar("Pedro");

        tabla.buscar("Mario");
    }
}