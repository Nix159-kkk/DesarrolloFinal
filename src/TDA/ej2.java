package TDA;
import java.util.Scanner;
public class ej2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Mascota m1=new Mascota(6767,"Totito",7,11);
        int opcion=-1;

        while(opcion!=0){
            System.out.println("Elija una opcion: ");
            System.out.println("1-Mostrar el nombre de la mascota.");
            System.out.println("2-Aumentar la edad de la mascota en 1.");
            System.out.println("3-Cambiar el peso de la mascota.");
            System.out.println("4-Mostrar todos los datos de la mascota.");
            System.out.println("0-Salir.");
            opcion=sc.nextInt();

            switch (opcion) {
                case 1:System.out.println(m1.getNombre());
                    
                    break;
                case 2:int nuevaEdad=m1.getEdad()+1;
                        m1.setEdad(nuevaEdad);
                        System.out.println(m1.getEdad());
                    break;
                case 3:System.out.println("Ingrese el peso deseado: ");
                        double nuevoPeso=sc.nextDouble();
                        m1.setPeso(nuevoPeso);
                        System.out.println(m1.getPeso());
                    break;
                case 4:System.out.println(m1.toString());
                
                    break;
                default:opcion=0;
                    break;
            }
        }
    }
}
