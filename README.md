# Tercer-lote-easy


# Ejercicio 21: Majority Element

## Idea del algoritmo

El problema pide encontrar el elemento mayoritario de un arreglo, es
decir, el que aparece mas de la mitad de las veces. El problema
garantiza que siempre existe uno.

Mi primera idea fue contar, para cada numero, cuantas veces aparece
en todo el arreglo, pero con arreglos grandes eso hace demasiadas
comparaciones y LeetCode marco Time Limit Exceeded. Por eso cambie la
solucion:

1. Ordeno el arreglo de menor a mayor.
2. Devuelvo el numero que queda en la posicion del medio, que es la
   posicion n / 2.

Esto funciona porque al ordenar, los numeros iguales quedan juntos en
un solo bloque. El elemento mayoritario aparece mas de la mitad de las
veces, asi que su bloque ocupa mas de la mitad de las posiciones y no
cabe completo en la mitad izquierda ni en la derecha del arreglo.
Por eso siempre cubre la posicion del medio.

Con `[2,2,1,1,1,2,2]`, el arreglo ordenado queda
`[1,1,2,2,2,2,2]`. Como n es 7, la posicion del medio es la 3, y ahi
esta el 2, que es el resultado.

## Clases utilizadas

- Arrays (java.util): es una clase de Java con herramientas para
  trabajar con arreglos. La use porque ordenar el arreglo yo mismo
  implicaba escribir un algoritmo de ordenamiento completo, y esta
  clase ya lo trae hecho. Use su metodo sort(), que ordena un arreglo
  de numeros de menor a mayor.

## Evidencia

![Evidencia Majority Element](img/capturas/ejercicio-21.png)


# Ejercicio 22: Excel Sheet Column Number

## Idea del algoritmo

El problema pide convertir el titulo de una columna de Excel (como A,
Z, AA o ZY) en su numero de columna. A vale 1, B vale 2, y asi hasta Z
que vale 26. Despues de Z sigue AA que vale 27.

Es parecido a leer un numero normal. Para leer 123 se hace: empiezo
con 0, luego 0 * 10 + 1 = 1, luego 1 * 10 + 2 = 12, luego
12 * 10 + 3 = 123. En Excel pasa lo mismo, pero en lugar de 10 se usa
26, porque hay 26 letras.

Mi solucion recorre el titulo de izquierda a derecha:

1. Empiezo con una variable total igual a 0.
2. Para cada letra calculo su valor restandole el caracter 'A' y
   sumando 1, asi A da 1, B da 2 y Z da 26.
3. Actualizo el total: lo multiplico por 26 y le sumo el valor de la
   letra.
4. Al terminar, devuelvo el total.

Con `AB`: la A da 0 * 26 + 1 = 1 y la B da 1 * 26 + 2 = 28.

## Evidencia

![Evidencia Excel Sheet Column Number](img/capturas/ejercicio-22.png)


# Ejercicio 23: Reverse Bits

## Idea del algoritmo

El problema pide tomar un numero entero, escribirlo en binario con 32
digitos (bits) y darle la vuelta, de modo que el ultimo bit pase a ser
el primero y el primero pase a ser el ultimo. Despues hay que devolver
el numero que representan esos 32 bits ya invertidos.

Mi solucion saca los bits del numero uno por uno, empezando por el
ultimo, y los va acomodando en un resultado de izquierda a derecha:

1. Empiezo con una variable resultado igual a 0.
2. Repito 32 veces, una por cada bit.
3. En cada vuelta saco el ultimo bit de n, que es el residuo de
   dividir n entre 2, y lo guardo en la variable bit.
4. Agrego ese bit al final del resultado: multiplico resultado por 2
   (que recorre sus bits una posicion a la izquierda, igual que
   multiplicar por 10 recorre las cifras de un numero decimal) y le
   sumo el bit.
5. Le quito el ultimo bit a n dividiendolo entre 2.
6. Al terminar las 32 vueltas, devuelvo resultado.

Siempre hago las 32 vueltas, aunque n ya haya llegado a 0, porque los
ceros de la izquierda tambien son bits y al invertirse pasan a la
derecha.

Con 4 bits y n = 0010: salen los bits 0, 1, 0, 0 y el resultado crece
0, 1, 2, 4, que es 0100.

## Evidencia

![Evidencia Reverse Bits](img/capturas/ejercicio-23.png)



# Ejercicio 24: Number of 1 Bits

## Idea del algoritmo

El problema pide contar cuantos bits valen 1 en la representacion
binaria de un numero entero positivo. Por ejemplo, 11 en binario es
1011 y tiene tres bits que valen 1.

Mi solucion revisa los bits del numero uno por uno, empezando por el
ultimo:

1. Empiezo con una variable cuenta igual a 0.
2. Repito mientras n sea mayor que 0.
3. En cada vuelta reviso el ultimo bit de n, que es el residuo de
   dividir n entre 2. Si ese residuo es 1, sumo uno a cuenta.
4. Le quito el ultimo bit a n dividiendolo entre 2.
5. Cuando n llega a 0, ya no quedan bits por revisar y devuelvo
   cuenta.

Dividir un numero binario entre 2 le quita el ultimo bit, igual que
dividir un numero decimal entre 10 le quita la ultima cifra.

Con n = 11 (1011): los bits que salen son 1, 1, 0 y 1, y como tres de
ellos valen 1, el resultado es 3.

## Evidencia

![Evidencia Number of 1 Bits](img/capturas/ejercicio-24.png)



# Ejercicio 25: Remove Linked List Elements

## Idea del algoritmo

El problema pide quitar de una lista enlazada todos los nodos cuyo
valor sea igual a un numero dado (val) y devolver el primer nodo de la
lista que queda.

Mi solucion tiene dos etapas:

1. Quitar los nodos del principio: mientras el primer nodo exista y su
   valor sea val, muevo el inicio de la lista al nodo siguiente. Esto
   se hace aparte porque el primer nodo no tiene un nodo anterior al
   que se le pueda cambiar el enlace.
2. Quitar los demas nodos: uso una variable actual que empieza en el
   primer nodo. Mientras actual y el nodo que le sigue existan,
   reviso el valor del nodo que sigue. Si es val, hago que actual
   apunte al nodo que esta despues de el, y asi se sale de la lista.
   En ese caso no avanzo, porque el nuevo nodo que quedo junto a
   actual tambien puede valer val. Si no es val, avanzo actual al
   siguiente nodo.

Al terminar devuelvo el primer nodo de la lista. Si todos los nodos
valian val, el inicio llega a null y se devuelve una lista vacia.

Con `[1,2,6,3]` y val 6, actual llega al 2, ve que el siguiente vale 6
y lo salta, y la lista queda `[1,2,3]`.

## Evidencia

![Evidencia Remove Linked List Elements](img/capturas/ejercicio-25.png)



# Ejercicio 26: Isomorphic Strings

## Idea del algoritmo

El problema pide saber si dos textos s y t son isomorfos, es decir, si
se pueden obtener uno del otro reemplazando cada caracter por otro, de
modo que todas las apariciones de un caracter se reemplacen por el
mismo caracter y dos caracteres distintos nunca se reemplacen por el
mismo.

Esto es lo mismo que pedir que los dos textos tengan el mismo patron
de repeticion: un caracter se repite en s justo cuando el caracter
correspondiente se repite en t.

Mi primera idea fue probar todas las parejas de posiciones, pero con
textos grandes hacia demasiadas comparaciones y LeetCode marco Time
Limit Exceeded. Por eso cambie la solucion y recorro los textos una
sola vez, usando dos arreglos como libretas:

1. Creo dos arreglos de 256 posiciones, vistoS y vistoT, todos en 0.
   Un caracter se usa como posicion del arreglo gracias a su codigo
   numerico, y 256 alcanza para todos los caracteres ASCII.
2. Recorro las posiciones i de los dos textos al mismo tiempo, y tomo
   el caracter a de s y el caracter b de t.
3. Si el valor guardado para a en vistoS es distinto del valor guardado
   para b en vistoT, los patrones de repeticion son distintos y
   devuelvo false.
4. Guardo i + 1 para a en vistoS y para b en vistoT, que indica la
   posicion en la que se vieron por ultima vez. Guardo i + 1 y no i
   para que el 0 siga significando que el caracter todavia no se ha
   visto.
5. Si termino de recorrer los textos sin diferencias, devuelvo true.

Con `foo` y `bar`: la o ya se habia visto en s pero la r es nueva en
t, y por eso el resultado es false.

## Evidencia

![Evidencia Isomorphic Strings](img/capturas/ejercicio-26.png)



# Ejercicio 27: Reverse Linked List

## Idea del algoritmo

El problema pide darle la vuelta a una lista enlazada: el ultimo nodo
pasa a ser el primero, el penultimo el segundo, y asi hasta el
principio. Hay que devolver el primer nodo de la lista ya invertida.

Mi solucion guarda los valores en una lista normal y luego los
reescribe en orden inverso:

1. Recorro la lista enlazada de principio a fin y guardo el valor de
   cada nodo en un ArrayList llamado valores.
2. Vuelvo a recorrer la lista desde el primer nodo. Uso una variable i
   que empieza en la ultima posicion de valores.
3. En cada nodo escribo el valor que esta en la posicion i de valores
   y despues resto uno a i, asi el primer nodo recibe el ultimo valor,
   el segundo recibe el penultimo, y asi sucesivamente.
4. Al terminar devuelvo el mismo primer nodo, que ya tiene la lista
   con los valores al reves.

Si la lista esta vacia, ningun ciclo se ejecuta y se devuelve null, que
es una lista vacia.

Con `[1,2,3]`: valores queda en `[1,2,3]`, y al reescribir de atras
hacia adelante los nodos quedan con 3, 2 y 1.

## Clases utilizadas

- ArrayList (java.util): es una lista que crece sola, a diferencia de
  un arreglo normal que tiene tamano fijo. La use porque no sabia de
  antemano cuantos nodos tenia la lista enlazada. Use su metodo add()
  para agregar un valor al final, get(i) para leer el valor de la
  posicion i y size() para saber cuantos valores guarde.

## Evidencia

![Evidencia Reverse Linked List](img/capturas/ejercicio-27.png)



# Ejercicio 28: Contains Duplicate

## Idea del algoritmo

El problema pide saber si algun valor aparece al menos dos veces en un
arreglo de enteros. Si todos los valores son distintos, la respuesta
es false.

Mi primera idea fue probar todas las parejas de posiciones, pero con
arreglos grandes hacia demasiadas comparaciones y LeetCode marco Time
Limit Exceeded. Por eso cambie la solucion:

1. Ordeno el arreglo de menor a mayor.
2. Recorro el arreglo comparando cada numero con el que le sigue.
3. Si algun numero es igual al siguiente, encontre un repetido y
   devuelvo true.
4. Si termino de recorrer el arreglo sin encontrar ninguno, devuelvo
   false.

Esto funciona porque al ordenar, los numeros iguales quedan juntos, uno
al lado del otro. Entonces basta con comparar cada numero con su
vecino, y no con todos los demas.

El ciclo llega hasta la penultima posicion porque el ultimo numero no
tiene un siguiente con quien compararse.

Con `[1,2,3,1]`, el arreglo ordenado queda `[1,1,2,3]`, y al comparar
la posicion 0 con la 1 los dos valores son 1, por eso el resultado es
true.

## Clases utilizadas

- Arrays (java.util): es una clase de Java con herramientas para
  trabajar con arreglos. La use porque ordenar el arreglo yo mismo
  implicaba escribir un algoritmo de ordenamiento completo, y esta
  clase ya lo trae hecho. Use su metodo sort(), que ordena un arreglo
  de numeros de menor a mayor.

## Evidencia

![Evidencia Contains Duplicate](img/capturas/ejercicio-28.png)



# Ejercicio 29: Contains Duplicate II

## Idea del algoritmo

El problema pide saber si existen dos posiciones distintas i y j del
arreglo con el mismo valor, tales que la distancia entre ellas sea
como maximo k.

Mi primera idea fue probar las parejas de posiciones cercanas, pero
cuando k es grande hacia demasiadas comparaciones y LeetCode marco
Time Limit Exceeded. Por eso cambie la solucion y recorro el arreglo
una sola vez, usando una libreta que guarda cada numero con la ultima
posicion en la que lo vi:

1. Creo un HashMap llamado libreta, vacio.
2. Recorro el arreglo con una posicion i.
3. Si el numero actual ya esta en la libreta y la distancia entre i y
   la posicion guardada es menor o igual que k, devuelvo true.
4. Si no, guardo el numero actual con la posicion i. Si el numero ya
   estaba, esta posicion reemplaza a la anterior.
5. Si termino de recorrer el arreglo sin encontrar nada, devuelvo
   false.

Basta con guardar la ultima posicion porque es la copia mas cercana. Si
esa ya esta a mas de k, las copias anteriores estan todavia mas lejos.

Con `[1,0,1,1]` y k = 1: el 1 de la posicion 2 esta a distancia 2 del
primero y no cuenta, pero el 1 de la posicion 3 esta a distancia 1 del
de la posicion 2, y por eso el resultado es true.

## Clases utilizadas

- HashMap (java.util): es una estructura que guarda pares clave-valor
  y permite buscar por clave en tiempo casi constante, sin recorrer
  todos los elementos. La use como una libreta: la clave es un numero
  que ya vi y el valor es la ultima posicion donde lo vi. Asi, para
  cada numero puedo saber al instante si ya aparecio antes y donde.
  Use sus metodos put() para anotar una clave con su valor (si la
  clave ya existe, reemplaza el valor), containsKey() para preguntar
  si una clave esta en la libreta y get() para leer su valor.

## Evidencia

![Evidencia Contains Duplicate II](img/capturas/ejercicio-29.png)


# Ejercicio 30: Summary Ranges

## Idea del algoritmo

El problema pide resumir un arreglo ordenado y sin repetidos en rangos
de numeros consecutivos. Cada rango se escribe como "a->b" si tiene
varios numeros, o como "a" si tiene uno solo.

Mi solucion recorre el arreglo agrupando los numeros que van seguidos:

1. Empiezo con una posicion i en 0 y una lista vacia de textos llamada
   resultado.
2. Mientras i este dentro del arreglo, guardo el numero de esa
   posicion como el inicio del rango y pongo una variable j igual a i.
3. Avanzo j mientras exista un numero siguiente y ese numero sea
   justo el actual mas 1. Cuando se rompe la cadena, el rango termina
   en la posicion j.
4. Si j es igual a i, el rango tiene un solo numero y agrego el inicio
   como texto. Si no, agrego el texto inicio->final.
5. Paso a la posicion siguiente al rango, que es j + 1, y repito.
6. Al terminar, devuelvo resultado.

Si el arreglo esta vacio, el ciclo no se ejecuta y se devuelve una
lista vacia.

Con `[0,1,2,4,5,7]`: el 0, 1 y 2 van seguidos y dan "0->2". El 4 y 5
dan "4->5". El 7 queda solo y da "7".

## Clases utilizadas

- List (java.util): es una interfaz de Java que describe una lista
  ordenada de elementos. La use porque el problema pide devolver una
  lista de textos (List<String>). Use su metodo add() para agregar un
  elemento al final.
- ArrayList (java.util): es la clase que implementa List usando un
  arreglo que crece solo. La use para crear la lista del resultado
  porque no sabia de antemano cuantos rangos iba a tener, y un arreglo
  normal tiene tamano fijo.

## Evidencia

![Evidencia Summary Ranges](img/capturas/ejercicio-30.png)

