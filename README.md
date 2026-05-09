Introducción

En este laboratorio se realizó una tabla hash en Java para almacenar datos utilizando una función hash basada en caracteres ASCII.

También se implementó el manejo de colisiones de forma vertical, buscando espacios vacíos hacia abajo cuando una posición ya estaba ocupada.

Funcionamiento

La función hash recibe una llave de tipo String y calcula un índice utilizando los valores ASCII de cada carácter.

Luego se aplica el módulo del tamaño de la tabla para obtener la posición donde se almacenará el dato.

Si la posición ya está ocupada, el programa busca la siguiente posición disponible hacia abajo.

Si no existen más espacios disponibles, el sistema muestra un mensaje indicando que ya no es posible almacenar más valores.

Lenguaje Utilizado
Java
Estructura
- Node.java
- Utils.java
- HashTable.java
- Main.java
Conclusión

Con este laboratorio se comprendió el funcionamiento básico de una tabla hash, el uso de funciones hash y el manejo de colisiones de forma vertical.
