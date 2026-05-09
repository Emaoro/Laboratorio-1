public class Utils {

    public static int hash(String llave, int tamanio) {

        int a = 0;

        for (int i = 0; i < llave.length(); i++) {

            int ascii = llave.charAt(i);

            a = a + ascii + 31;
        }

        int indice = a % tamanio;

        return indice;
    }
}