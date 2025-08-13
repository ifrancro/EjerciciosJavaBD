//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Ejercicio1();
        //Ejercicio2();
        //Ejercicio3();
        //Ejercicio4();
        //Ejercicio5();
        //Ejercicio6();
        //Ejercicio7();
        //Ejercicio8();
        //Ejercicio9();
        //Ejercicio10();
        //Ejercicio11();
        //Ejercicio12();
        //Ejercicio13();
        //Ejercicio14();
        //Ejercicio15();
    }
    
    public static void Ejercicio1() {
        String oracion = "hola mundo";
        String resultado = invertirPalabras(oracion);
        System.out.println("Original: " + oracion);
        System.out.println("Invertido: " + resultado);
        System.out.println();
    }
    
    public static void Ejercicio2() {
        int[] arreglo = {1, 2, 3, 4, 5};
        int suma = sumarArreglo(arreglo, 0);
        System.out.println("Arreglo: " + java.util.Arrays.toString(arreglo));
        System.out.println("Suma: " + suma);
        System.out.println();
    }
    
    public static void Ejercicio3() {
        int base = 2;
        int exponente = 5;
        int resultado = potencia(base, exponente);
        System.out.println("Base: " + base + ", Exponente: " + exponente);
        System.out.println("Resultado: " + resultado);
        System.out.println();
    }
    
    public static void Ejercicio4() {
        int filas = 3;
        int columnas = 3;
        int caminos = numeroCaminos(filas, columnas);
        System.out.println("Cuadrícula: " + filas + "x" + columnas);
        System.out.println("Caminos posibles: " + caminos);
        System.out.println();
    }
    
    public static void Ejercicio5() {
        String cadena = "Hola Mundo";
        int vocales = contarVocales(cadena, 0);
        System.out.println("Cadena: " + cadena);
        System.out.println("Vocales encontradas: " + vocales);
        System.out.println();
    }
    
    public static void Ejercicio6() {
        int numero = 9875;
        int resultado = sumaDigitosUnico(numero);
        System.out.println("Número original: " + numero);
        System.out.println("Suma hasta dígito único: " + resultado);
        System.out.println();
    }
    
    public static void Ejercicio7() {
        int n = 8;
        System.out.println("Secuencia de Fibonacci para n = " + n + ":");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
        System.out.println();
    }
    
    public static void Ejercicio8() {
        String cadena1 = "ana";
        String cadena2 = "hola";
        boolean esPalindromo1 = esPalindromo(cadena1, 0, cadena1.length() - 1);
        boolean esPalindromo2 = esPalindromo(cadena2, 0, cadena2.length() - 1);
        System.out.println("Cadena: " + cadena1);
        System.out.println("¿Es palíndromo? " + esPalindromo1);
        System.out.println("Cadena: " + cadena2);
        System.out.println("¿Es palíndromo? " + esPalindromo2);
        System.out.println();
    }
    
    public static void Ejercicio9() {
        int[] arreglo = {1, 3, 5, 7, 9, 11, 13};
        int elemento1 = 7;
        int elemento2 = 10;
        boolean encontrado1 = buscarElemento(arreglo, elemento1, 0);
        boolean encontrado2 = buscarElemento(arreglo, elemento2, 0);
        System.out.println("Arreglo: " + java.util.Arrays.toString(arreglo));
        System.out.println("¿Está " + elemento1 + " en el arreglo? " + encontrado1);
        System.out.println("¿Está " + elemento2 + " en el arreglo? " + encontrado2);
        System.out.println();
    }
    
    public static void Ejercicio10() {
        int n = 3;
        System.out.println("Torre de Hanoi para " + n + " discos:");
        torreHanoi(n, 'A', 'C', 'B');
        System.out.println();
    }
    
    public static void Ejercicio11() {
        int[] arreglo = {1, 2, 3, 4, 5, 6, 7, 8};
        int sumaPares = sumarElementosPares(arreglo, 0);
        System.out.println("Arreglo: " + java.util.Arrays.toString(arreglo));
        System.out.println("Suma de elementos pares: " + sumaPares);
        System.out.println();
    }
    
    public static void Ejercicio12() {
        int numero = 5;
        long factorial = calcularFactorial(numero);
        System.out.println("Número: " + numero);
        System.out.println("Factorial: " + factorial);
        System.out.println();
    }
    
    public static void Ejercicio13() {
        String cadena = "programacion";
        char caracter = 'a';
        int ocurrencias = contarOcurrencias(cadena, caracter, 0);
        System.out.println("Cadena: " + cadena);
        System.out.println("Carácter: " + caracter);
        System.out.println("Ocurrencias: " + ocurrencias);
        System.out.println();
    }
    
    public static void Ejercicio14() {
        int[] arreglo = {3, 7, 2, 9, 1, 8, 5};
        int maximo = encontrarMaximo(arreglo, 0);
        System.out.println("Arreglo: " + java.util.Arrays.toString(arreglo));
        System.out.println("Valor máximo: " + maximo);
        System.out.println();
    }
    
    public static void Ejercicio15() {
        String cadena = "ABC";
        System.out.println("Permutaciones de '" + cadena + "':");
        generarPermutaciones(cadena, "");
        System.out.println();
    }
    
    public static void Ejercicio16() {
        String cadena = "hola mundo";
        String invertida = invertirCadena(cadena);
        System.out.println("Cadena original: " + cadena);
        System.out.println("Cadena invertida: " + invertida);
        System.out.println();
    }
    
    public static void Ejercicio17() {
        int numero = 12345;
        int suma = sumarDigitos(numero);
        System.out.println("Número: " + numero);
        System.out.println("Suma de dígitos: " + suma);
        System.out.println();
    }
    
    public static void Ejercicio18() {
        int n = 3;
        System.out.println("Combinaciones de paréntesis balanceados para n = " + n + ":");
        generarParentesisBalanceados(n, n, "");
        System.out.println();
    }
    
    public static void Ejercicio19() {
        int[] arreglo = {4, 8, 2, 11, 6, 3, 9};
        int maximo = encontrarMaximoArreglo(arreglo, 0);
        System.out.println("Arreglo: " + java.util.Arrays.toString(arreglo));
        System.out.println("Valor máximo: " + maximo);
        System.out.println();
    }
    
    public static void Ejercicio20() {
        int[][] laberinto = {
            {1, 1, 1, 0, 1},
            {0, 0, 1, 1, 1},
            {1, 1, 1, 0, 1},
            {1, 0, 0, 0, 1},
            {1, 1, 1, 1, 1}
        };
        
        System.out.println("Laberinto:");
        imprimirLaberinto(laberinto);
        
        boolean existeCamino = encontrarCamino(laberinto, 0, 0);
        System.out.println("¿Existe camino? " + existeCamino);
        System.out.println();
    }
    
    //Forma parte del ejercicio 1
    private static String invertirPalabras(String oracion) {
        if (oracion == null || oracion.trim().isEmpty()) {
            return "";
        }

        String[] palabras = oracion.trim().split("\\s+");

        if (palabras.length == 1) {
            return palabras[0];
        }

        String primeraPalabra = palabras[0];
        String restoOracion = oracion.substring(oracion.indexOf(primeraPalabra) + primeraPalabra.length()).trim();

        return invertirPalabras(restoOracion) + " " + primeraPalabra;
    }
    
    //Forma parte del ejercicio 2
    private static int sumarArreglo(int[] arreglo, int indice) {
        // Caso base: si el índice llega al final del arreglo
        if (indice >= arreglo.length) {
            return 0;
        }
        
        // Caso recursivo: sumar el elemento actual + la suma del resto
        return arreglo[indice] + sumarArreglo(arreglo, indice + 1);
    }
    
    //Forma parte del ejercicio 3
    private static int potencia(int base, int exponente) {
        // Caso base: cualquier número elevado a 0 es 1
        if (exponente == 0) {
            return 1;
        }
        
        // Caso base: cualquier número elevado a 1 es el mismo número
        if (exponente == 1) {
            return base;
        }
        
        // Caso recursivo: base * base^(exponente-1)
        return base * potencia(base, exponente - 1);
    }
    
    //Forma parte del ejercicio 4
    private static int numeroCaminos(int filas, int columnas) {
        // Caso base: si solo hay una fila o una columna, solo hay un camino
        if (filas == 1 || columnas == 1) {
            return 1;
        }
        
        // Caso recursivo: caminos moviéndose a la derecha + caminos moviéndose abajo
        return numeroCaminos(filas - 1, columnas) + numeroCaminos(filas, columnas - 1);
    }
    
    //Forma parte del ejercicio 5
    private static int contarVocales(String cadena, int indice) {
        // Caso base: si llegamos al final de la cadena
        if (indice >= cadena.length()) {
            return 0;
        }
        
        // Obtener el carácter actual
        char caracter = Character.toLowerCase(cadena.charAt(indice));
        
        // Verificar si es vocal
        boolean esVocal = caracter == 'a' || caracter == 'e' || caracter == 'i' || 
                         caracter == 'o' || caracter == 'u';
        
        // Caso recursivo: contar vocales en el resto de la cadena + 1 si el actual es vocal
        return (esVocal ? 1 : 0) + contarVocales(cadena, indice + 1);
    }
    
    //Forma parte del ejercicio 6
    private static int sumaDigitosUnico(int numero) {
        // Caso base: si el número ya es de un solo dígito
        if (numero < 10) {
            return numero;
        }
        
        // Sumar todos los dígitos del número actual
        int suma = 0;
        int temp = numero;
        while (temp > 0) {
            suma += temp % 10;
            temp /= 10;
        }
        
        // Caso recursivo: aplicar la misma función al resultado de la suma
        return sumaDigitosUnico(suma);
    }
    
    //Forma parte del ejercicio 7
    private static int fibonacci(int n) {
        // Caso base 1: F(0) = 0
        if (n == 0) {
            return 0;
        }
        
        // Caso base 2: F(1) = 1
        if (n == 1) {
            return 1;
        }
        
        // Caso recursivo: F(n) = F(n-1) + F(n-2)
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    //Forma parte del ejercicio 8
    private static boolean esPalindromo(String cadena, int inicio, int fin) {
        // Caso base 1: si solo queda un carácter o ninguno
        if (inicio >= fin) {
            return true;
        }
        
        // Caso base 2: si los caracteres en los extremos no coinciden
        if (Character.toLowerCase(cadena.charAt(inicio)) != Character.toLowerCase(cadena.charAt(fin))) {
            return false;
        }
        
        // Caso recursivo: verificar el resto de la cadena
        return esPalindromo(cadena, inicio + 1, fin - 1);
    }
    
    //Forma parte del ejercicio 9
    private static boolean buscarElemento(int[] arreglo, int elemento, int indice) {
        // Caso base 1: si llegamos al final del arreglo sin encontrar el elemento
        if (indice >= arreglo.length) {
            return false;
        }
        
        // Caso base 2: si encontramos el elemento
        if (arreglo[indice] == elemento) {
            return true;
        }
        
        // Caso recursivo: buscar en el resto del arreglo
        return buscarElemento(arreglo, elemento, indice + 1);
    }
    
    //Forma parte del ejercicio 10
    private static void torreHanoi(int n, char origen, char destino, char auxiliar) {
        // Caso base: si solo hay un disco, moverlo directamente
        if (n == 1) {
            System.out.println("Mover disco 1 de " + origen + " a " + destino);
            return;
        }
        
        // Paso 1: Mover n-1 discos de origen a auxiliar usando destino como auxiliar
        torreHanoi(n - 1, origen, auxiliar, destino);
        
        // Paso 2: Mover el disco n (el más grande) de origen a destino
        System.out.println("Mover disco " + n + " de " + origen + " a " + destino);
        
        // Paso 3: Mover n-1 discos de auxiliar a destino usando origen como auxiliar
        torreHanoi(n - 1, auxiliar, destino, origen);
    }
    
    //Forma parte del ejercicio 11
    private static int sumarElementosPares(int[] arreglo, int indice) {
        // Caso base: si llegamos al final del arreglo
        if (indice >= arreglo.length) {
            return 0;
        }
        
        // Verificar si el elemento actual es par
        int elementoActual = arreglo[indice];
        boolean esPar = elementoActual % 2 == 0;
        
        // Caso recursivo: sumar el elemento actual si es par + la suma del resto
        return (esPar ? elementoActual : 0) + sumarElementosPares(arreglo, indice + 1);
    }
    
    //Forma parte del ejercicio 12
    private static long calcularFactorial(int n) {
        // Caso base: factorial de 0 es 1
        if (n == 0) {
            return 1;
        }
        
        // Caso base: factorial de 1 es 1
        if (n == 1) {
            return 1;
        }
        
        // Caso recursivo: n! = n * (n-1)!
        return n * calcularFactorial(n - 1);
    }
    
    //Forma parte del ejercicio 13
    private static int contarOcurrencias(String cadena, char caracter, int indice) {
        // Caso base: si llegamos al final de la cadena
        if (indice >= cadena.length()) {
            return 0;
        }
        
        // Obtener el carácter actual
        char caracterActual = cadena.charAt(indice);
        
        // Verificar si el carácter actual coincide con el buscado
        boolean coincide = Character.toLowerCase(caracterActual) == Character.toLowerCase(caracter);
        
        // Caso recursivo: contar ocurrencias en el resto de la cadena + 1 si coincide
        return (coincide ? 1 : 0) + contarOcurrencias(cadena, caracter, indice + 1);
    }
    
    //Forma parte del ejercicio 14
    private static int encontrarMaximo(int[] arreglo, int indice) {
        // Caso base: si llegamos al final del arreglo
        if (indice >= arreglo.length) {
            return Integer.MIN_VALUE; // Valor mínimo para comparaciones
        }
        
        // Caso base: si es el último elemento
        if (indice == arreglo.length - 1) {
            return arreglo[indice];
        }
        
        // Obtener el máximo del resto del arreglo
        int maximoResto = encontrarMaximo(arreglo, indice + 1);
        
        // Retornar el máximo entre el elemento actual y el máximo del resto
        return Math.max(arreglo[indice], maximoResto);
    }
    
    //Forma parte del ejercicio 15
    private static void generarPermutaciones(String cadena, String permutacionActual) {
        // Caso base: si la cadena está vacía, imprimir la permutación completa
        if (cadena.isEmpty()) {
            System.out.println(permutacionActual);
            return;
        }
        
        // Para cada carácter en la cadena
        for (int i = 0; i < cadena.length(); i++) {
            // Tomar el carácter en la posición i
            char caracter = cadena.charAt(i);
            
            // Crear la nueva cadena sin el carácter seleccionado
            String nuevaCadena = cadena.substring(0, i) + cadena.substring(i + 1);
            
            // Llamada recursiva con la nueva cadena y la permutación actualizada
            generarPermutaciones(nuevaCadena, permutacionActual + caracter);
        }
    }
    
    //Forma parte del ejercicio 16
    private static String invertirCadena(String cadena) {
        // Caso base: si la cadena está vacía o tiene un solo carácter
        if (cadena.length() <= 1) {
            return cadena;
        }
        
        // Caso recursivo: último carácter + invertir el resto de la cadena
        return cadena.charAt(cadena.length() - 1) + invertirCadena(cadena.substring(0, cadena.length() - 1));
    }
    
    //Forma parte del ejercicio 17
    private static int sumarDigitos(int numero) {
        // Caso base: si el número es menor que 10 (un solo dígito)
        if (numero < 10) {
            return numero;
        }
        
        // Caso recursivo: último dígito + suma de dígitos del resto del número
        return numero % 10 + sumarDigitos(numero / 10);
    }
    
    //Forma parte del ejercicio 18
    private static void generarParentesisBalanceados(int abiertos, int cerrados, String combinacion) {
        // Caso base: si no quedan paréntesis por usar
        if (abiertos == 0 && cerrados == 0) {
            System.out.println(combinacion);
            return;
        }
        
        // Si quedan paréntesis abiertos, podemos agregar uno
        if (abiertos > 0) {
            generarParentesisBalanceados(abiertos - 1, cerrados, combinacion + "(");
        }
        
        // Si hay más paréntesis cerrados que abiertos, podemos agregar uno cerrado
        if (cerrados > abiertos) {
            generarParentesisBalanceados(abiertos, cerrados - 1, combinacion + ")");
        }
    }
    
    //Forma parte del ejercicio 19
    private static int encontrarMaximoArreglo(int[] arreglo, int indice) {
        // Caso base: si llegamos al final del arreglo
        if (indice >= arreglo.length) {
            return Integer.MIN_VALUE;
        }
        
        // Caso base: si es el último elemento
        if (indice == arreglo.length - 1) {
            return arreglo[indice];
        }
        
        // Obtener el máximo del resto del arreglo
        int maximoResto = encontrarMaximoArreglo(arreglo, indice + 1);
        
        // Retornar el máximo entre el elemento actual y el máximo del resto
        return Math.max(arreglo[indice], maximoResto);
    }
    
    //Forma parte del ejercicio 20
    private static boolean encontrarCamino(int[][] laberinto, int fila, int columna) {
        int filas = laberinto.length;
        int columnas = laberinto[0].length;
        
        // Caso base: si estamos fuera de los límites o en una pared
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas || laberinto[fila][columna] == 0) {
            return false;
        }
        
        // Caso base: si llegamos al destino (esquina inferior derecha)
        if (fila == filas - 1 && columna == columnas - 1) {
            return true;
        }
        
        // Marcar la celda actual como visitada
        laberinto[fila][columna] = 0;
        
        // Intentar moverse en las cuatro direcciones: derecha, abajo, izquierda, arriba
        boolean caminoEncontrado = encontrarCamino(laberinto, fila, columna + 1) ||  // Derecha
                                   encontrarCamino(laberinto, fila + 1, columna) ||  // Abajo
                                   encontrarCamino(laberinto, fila, columna - 1) ||  // Izquierda
                                   encontrarCamino(laberinto, fila - 1, columna);    // Arriba
        
        // Restaurar la celda (backtracking)
        laberinto[fila][columna] = 1;
        
        return caminoEncontrado;
    }
    
    private static void imprimirLaberinto(int[][] laberinto) {
        for (int i = 0; i < laberinto.length; i++) {
            for (int j = 0; j < laberinto[0].length; j++) {
                System.out.print(laberinto[i][j] + " ");
            }
            System.out.println();
        }
    }
}