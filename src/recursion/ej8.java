package recursion;
import java.util.Scanner;
/*Diseñar e implementar un algoritmo recursivo que retorne true si una oración es un palíndromo. 
Un palíndromo es una oración capicúa (no se contabiliza las mayúsculas y minúsculas ni los 
espacios en blanco): 
Ejemplos de palíndromos: “NEUQUEN”; “Somos o no somos”; “Yo hago yoga hoy” “Anita lava la 
tina”; “Sé verlas al revés”. */
public class ej8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Ingrese una palabra u oracion:");
        String palabra=sc.next();
        System.out.println(esPalindromo(palabra.trim().toLowerCase(),0));


    }
    public static boolean esPalindromo(String palabra,int pos){
        boolean verifica;
        int posFinal=palabra.length()-1-pos;
            if(pos>=posFinal){
                verifica=true;
            }else{
                if(palabra.charAt(pos)==palabra.charAt(posFinal)){
                verifica=esPalindromo(palabra, pos+1);
                }else{
                    verifica=false;
                }
            }
            
        return verifica;
    }
}
