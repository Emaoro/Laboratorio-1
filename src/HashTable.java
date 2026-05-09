public class HashTable {

    Nodo[] tabla;
    int tamanio;

    public HashTable(int tamanio) {

        this.tamanio = tamanio;

        tabla = new Nodo[tamanio];
    }

    // INSERTAR
    public void insertar(String llave, String valor) {

        int indice = Utils.hash(llave, tamanio);

        System.out.println("\n--------------------------------");
        System.out.println("Llave: " + llave);
        System.out.println("Indice calculado: " + indice);

        // SI ESTA VACIO
        if (tabla[indice] == null) {

            tabla[indice] = new Nodo(llave, valor);

            System.out.println("Guardado en posicion " + indice);
        }

        // SI HAY COLISION
        else {

            System.out.println("Colision detectada");

            boolean guardado = false;

            // BUSCAR HACIA ABAJO
            for (int i = indice + 1; i < tamanio; i++) {

                if (tabla[i] == null) {

                    tabla[i] = new Nodo(llave, valor);

                    System.out.println("Guardado en posicion vertical " + i);

                    guardado = true;

                    break;
                }
            }

            // SI YA NO HAY ESPACIO
            if (guardado == false) {

                System.out.println("No es posible almacenar más valores");
            }
        }
    }

    // BUSCAR
    public void buscar(String llave) {

        boolean encontrado = false;

        for (int i = 0; i < tamanio; i++) {

            if (tabla[i] != null) {

                if (tabla[i].key.equals(llave)) {

                    System.out.println("\n===== DATO ENCONTRADO =====");
                    System.out.println("Posicion: " + i);
                    System.out.println("Llave: " + tabla[i].key);
                    System.out.println("Valor: " + tabla[i].value);

                    encontrado = true;

                    break;
                }
            }
        }

        if (encontrado == false) {

            System.out.println("\nNo se encontro la llave");
        }
    }

    // MOSTRAR TABLA
    public void mostrar() {

        System.out.println("\n========== TABLA HASH ==========");

        for (int i = 0; i < tamanio; i++) {

            System.out.print("Posicion " + i + ": ");

            if (tabla[i] == null) {

                System.out.println("vacio");
            }

            else {

                System.out.println(
                        tabla[i].key + " -> " + tabla[i].value);
            }
        }

        System.out.println("================================");
    }
}