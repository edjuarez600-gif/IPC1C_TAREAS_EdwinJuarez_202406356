import java.util.Scanner;

/*
 *Universidad de San Carlos de Guatemala
 * Curso IPC1
 * Seccion: C
 * 202406356
 * Tarea 2: Fundamentos en Java
 *
 * Programa creado para validar datos numericos
 * ingresados por el usuario, utilizando arreglos
 * unidimensionales y bidimensionales,
 * permitiendo realizar operaciones basicas
 * matematicas
 */
public class Tarea2 {
    // Variables globales
    static Scanner scanner = new Scanner(System.in);
    // Tipos de datos primitivos
    static int cantidad;
    static double promedio;

    public static void main(String[] args) {
        //Inicio del programa
        System.out.println("===========================");
        System.out.println("TAREA 2 - FUNDAMENTOS DE JAVA");
        System.out.println("===========================");
        cantidad = leerCantidad();
        int[] valores = leerArreglo(cantidad);
        mostrarResultados(valores);
        int[][] matriz = leerMatriz();
        mostrarMatriz(matriz);
    }

    // Metodo encargado de los arreglos unidimensionales
    // Validacion de numeros enteros entre 1 y 100
    public static int[] leerArreglo(int cantidad) {
        int[] numeros = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            while (true) {
                System.out.print("Ingrese el numero " + (i + 1) + ": ");
                if (scanner.hasNextInt()) {
                    int valor = scanner.nextInt();
                    if (valor >= 1 && valor <= 100) {
                        numeros[i] = valor;
                        break;
                    } else {
                        System.out.println("El numero debe estar entre 1 y 100.");
                    }
                } else {
                    System.out.println("Debe ingresar un numero entero.");
                    scanner.next();
                }
            }
        }
        return numeros;
    }

    // Desarrolo de calculo, muestra de valor mayor, menor
    // y promedio de valores
    public static void mostrarResultados(int[] numeros) {
        int mayor = numeros[0];
        int menor = numeros[0];
        int suma = 0;
        for (int numero : numeros) {
            if (numero > mayor) {
                mayor = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
            suma += numero;
        }
        promedio = (double) suma / numeros.length;
        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
        System.out.println("Promedio: " + promedio);
    }

    // Lectura de matrices
    public static int[][] leerMatriz() {
        int[][] matriz = new int[3][3];
        System.out.println("\nIngrese los valores de la matriz 3x3:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                while (true) {
                    System.out.print("Elemento [" + i + "][" + j + "]: ");
                    if (scanner.hasNextInt()) {
                        int valor = scanner.nextInt();
                        if (valor >= 1 && valor <= 100) {
                            matriz[i][j] = valor;
                            break;
                        } else {
                            System.out.println("El número debe estar entre 1 y 100.");
                        }
                    } else {

                        System.out.println("Debe ingresar un número entero.");
                        scanner.next();
                    }
                }
            }
        }
        return matriz;
    }

    // Muestra de matrices calculada
    public static void mostrarMatriz(int[][] matriz) {
        int suma = 0;
        System.out.println("\n===== MATRIZ =====");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
                suma += matriz[i][j];
            }
            System.out.println();
        }

        System.out.println("\nSuma de todos los elementos: " + suma);
    }

    // Lectura de cantidad de numeros
    public static int leerCantidad() {
        int n = 0;
        while (true) {
            System.out.print("Ingrese la cantidad de números (1-20): ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                if (n >= 1 && n <= 20) {
                    return n;
                }
                System.out.println("Debe estar entre 1 y 20.");
            } else {
                System.out.println("Debe ingresar un número entero.");
                scanner.next();
            }
        }
    }
}