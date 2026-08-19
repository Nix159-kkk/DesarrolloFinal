package recursion;
/* Dada una matriz de enteros implementar un algoritmo recursivo que calcule la suma de los 
elementos de cada columna y vaya mostrando el valor sumado para cada columna.  */
public class ej14 {
    public static void main(String[] args) {
        int[][] matriz={{1,2,3},{6,7,8},{10,15,19}};

    }
    public static int sumaColumnas(int[][] matriz, int i, int j){
        int sumaCol=0;
        if(j<matriz[0].length){
            if(i<matriz.length){
                sumaCol+=matriz[j][i];
                
            }
        }
    }
}
