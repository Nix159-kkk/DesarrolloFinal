package recursion;
import java.util.Scanner;
/*Diseñar e implementar un algoritmo recursivo que lea una secuencia de dígitos (en cada 
llamada recursiva debe leer un número) y cuente cuántos son múltiplos de 3 hasta que se 
ingrese el valor 0. */
public class ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero:");
        int num=sc.nextInt();
        int mult=multiplos(num);
        System.out.println(mult);

        

    }
    public static int multiplos(int num){
        int cont=0;
        if(num!=0){
            int ultimoDigito=num%10;
            if((ultimoDigito%3)==0 &&ultimoDigito!=0){
                cont++;
            }
            cont+=multiplos(num/10);
        }
        return cont;

    }
}
