package recursion;
/*Diseñar e implementar un algoritmo recursivo que obtenga el número mayor de una matriz 
numérica. */
public class ej13 {
    public static void main(String[] args) {
        int[][] matriz={{1,2,3},{8,9,5},{1,2,1}};
        System.out.println(numeroMayor(matriz,0,0));
    }
    public static int numeroMayor(int[][] matriz,int i, int j){
        int mayor=0;
        if(i<matriz.length){
            if(j<matriz[0].length){
                mayor=numeroMayor(matriz,i,j+1);
                if(mayor<matriz[i][j]){
                    mayor=matriz[i][j];
                }
            }else{
                j=0;
                mayor=numeroMayor(matriz, i+1, j);
            }
        }
        return mayor;
    }
    
}
