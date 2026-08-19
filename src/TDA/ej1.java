package TDA;
import java.util.Scanner;
public class ej1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double precio=150;
        Terreno t1=new Terreno(6767,3,6,8);

        int opciones=-1;
        while(opciones!=0){
            System.out.println("Elige una opcion: ");
            System.out.println("1-Mostrar el perímetro del terreno y la cantidad de alambre si se desea poner un cerco que de tres vueltas alrededor del terreno");
            System.out.println("2-Calcular la superficie del terreno y el costo de limpiarlo si la limpieza cuesta $150 por metro cuadrado");
            System.out.println("3-Calcular le valor del terreno.");
            System.out.println("0-Salir.");
            opciones=sc.nextInt();

            switch (opciones) {
                case 1:System.out.println("Perimetro del terreno: "+t1.superficie()+" Con cerco: "+3*t1.superficie());
                    
                    break;
                case 2:System.out.println("Superficie: "+t1.superficie()+" Costo de limpieza: "+precio*t1.superficie());

                    break;
                case 3:System.out.println("Ingrese el costo por metro cuadrado:");
                        int costo=sc.nextInt();
                        System.out.println(t1.valorM2(costo));
                        
                    break;
                default:opciones=0;
                    break;
            }
        }
    }
}
