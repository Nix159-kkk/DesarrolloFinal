package recursion;
import java.util.Scanner;
/*Diseñar e implementar un algoritmo recursivo para obtener el número mayor de un arreglo 
numérico.  */
public class ej6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arreglo={9,8,4,3,7,2,3,6,7};
        System.out.println(mayorNum(arreglo, 0));

    }
    public static int mayorNum(int[] arreglo,int pos){
        int res;
        if(pos==arreglo.length-1){
            res=arreglo[pos];
        }else{
            int restoMayor=mayorNum(arreglo, pos+1);
            if(arreglo[pos]>restoMayor){
                res=arreglo[pos];
            }else{
                res=restoMayor;
            }
        }
        return res;
        
    }
}
