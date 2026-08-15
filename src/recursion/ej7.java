package recursion;
import java.util.Scanner;
/*Diseñar e implementar un algoritmo recursivo para calcular y mostrar la suma de cada una de
las filas de una matriz de enteros. 
Utilice dos módulos recursivos, uno para recorrer la matriz y mostrar el resultado, y otro 
para el cálculo de la suma. */
public class ej7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] matriz={{1,2,3},{4,5,6}};
        recorrerYMostrar(matriz, 0);

    }
    public static void recorrerYMostrar(int[][] matriz, int fila) {
        if (fila < matriz.length) {
            int sumaFilaActual = sumarFila(matriz[fila], 0);
            
            System.out.println("La suma de la fila " + fila + " es: " + sumaFilaActual);
            
            recorrerYMostrar(matriz, fila + 1);
        }
    }

    public static int sumarFila(int[] fila, int col) {
        int resultado;
        
        if (col == fila.length) {
            resultado = 0;
        } else {
            resultado = fila[col] + sumarFila(fila, col + 1);
        }
        
        return resultado;
    }
}
