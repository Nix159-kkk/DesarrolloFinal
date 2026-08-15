package recursion;
import java.util.Scanner;
/*Diseñar e implementar un algoritmo recursivo que dado un arreglo de caracteres y un caracter
indique si se encuentra el caracter en el arreglo dado. */
public class ej12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char[] arreglo={'g','f','i','q','t','a','e','z'};
        System.out.println("Ingrese un caracter: ");
        char carac=sc.next().charAt(0);
        System.out.println(encontrarCaracter(arreglo, carac, 0));
    }
    public static boolean encontrarCaracter(char[] arreglo, char carac,int pos){
        boolean encontrado=false;
        if(pos<arreglo.length){
            if(carac==arreglo[pos]){
                encontrado=true;
            }else{
                encontrado=encontrarCaracter(arreglo, carac, pos+1);
            }
        }
        return encontrado;
    }
}
