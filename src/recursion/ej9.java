package recursion;
import java.util.Scanner;
/*Diseñar e implementar un algoritmo recursivo que dados dos números (divisor y dividendo) 
realice la división por restas sucesivas.
EL ALGORITMO DE RESTAS SUCESIVAS PARA REALIZAR LA DIVISIÓN ENTERA DE DOS NÚMEROS POSITIVOS CONSISTE EN 
IR RESTANDO AL DIVIDENDO EL DIVISOR HASTA OBTENER UN RESULTADO MENOR QUE EL DIVISOR, QUE SERÁ EL RESTO 
DE LA DIVISIÓN. EL NÚMERO DE RESTAS EFECTUADO SERÁ EL COCIENTE.
EJ: 56 DIV 15 = 3 Y DE RESTO 11
56 - 15(divisor) = 41 🡪 COMO 41 ES MAYOR A 15, SIGO RESTANDO
41 - 15 = 26 🡪 COMO 26 ES MAYOR A 15, SIGO RESTANDO
26 - 15 = 11 🡪 11 ES EL RESTO (PORQUE ES MENOR A 15) Y COMO HEMOS HECHO 3 RESTAS, EL COCIENTE ES 3.
 */
public class ej9 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Ingrese dividendo y divisor:");
        int dividendo=sc.nextInt();
        int divisor=sc.nextInt();
        System.out.println(restaSucesiva(dividendo, divisor,0));
    }
    public static int restaSucesiva(int dividendo, int divisor,int cociente){

        if(dividendo>=divisor){
            dividendo=dividendo-divisor;
            cociente=restaSucesiva(dividendo, divisor,cociente+1);
        }
        return cociente;
    }
}
