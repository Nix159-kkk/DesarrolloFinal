package recursion;
import java.util.Scanner;
/*Diseñar e implementar un algoritmo recursivo para verificar si todos los dígitos de un número 
son iguales (por ejemplo si el número es 111 debe retornar true, si el número es 12111 debe 
retornar false). */
public class ej4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Ingrese un numero: ");
        int num=sc.nextInt();
        if (verificarDigitosIguales(num)) {
            System.out.println("Todos los digitos son iguales");
        } else {                                
            System.out.println("Los digitos no son iguales");
        }
        
    }
    public static boolean verificarDigitosIguales(int num) {
        boolean verifica=false;
        if(num<10){
            verifica=true;
        }else{
            int ultimoDigito=num%10;
            int penultimoDigito=(num/10)%10;
            if(ultimoDigito==penultimoDigito){
                verifica=verificarDigitosIguales(num/10);
            }
        }
        return verifica;
    }
}
