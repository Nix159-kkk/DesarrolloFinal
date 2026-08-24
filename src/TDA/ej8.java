package TDA;
import java.util.Scanner;
public class ej8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Avion[] aviones=new Avion[10];
        aviones[0]=new Avion("TGA","FIFA",50,600,900);
        aviones[1]=new Avion("GAGA","PES",70,100,120);
        aviones[2]=new Avion("PSA","BOLA",10,800,1000);
        int opcion=-1;
        int cantidadActual=3;

        while(opcion!=0){
            System.out.println("Elija una opcion: ");
            System.out.println("1-Cargar los datos de un nuevo avion.");
            System.out.println("2-Mostrar el avion que tiene mayor velocidad.");
            System.out.println("3-Mostrar la cantidad de asientos de avion.");
            System.out.println("4-Mostrar cuantos aviones tiene la empresa.");
            System.out.println("5-Mostrar el promedio de Km recorridos por todos los aviones.");
            System.out.println("0-Salir.");
            opcion=sc.nextInt();

            switch (opcion) {
                case 1:System.out.println("Ingrese el identificador.");
                        String id=sc.next();
                        System.out.println("Ingrese el modelo.");
                        String modelo=sc.next();
                        System.out.println("Ingrese la cantidad de asientos.");
                        int cantAsientos=sc.nextInt();
                        System.out.println("Ingrese los km recorridos.");
                        double kmRecorridos=sc.nextDouble();
                        System.out.println("Ingrese la velocidad promedio.");
                        double velProm=sc.nextDouble();
                        aviones[cantidadActual]=new Avion(id,modelo,cantAsientos,kmRecorridos,velProm);
                        cantidadActual++;
                    
                    break;
                case 2:if(cantidadActual==0){
                        System.out.println("No hay aviones cargados.");
                        }else{
                            Avion avionVeloz=aviones[0];
                            for(int i=0;i<cantidadActual;i++){
                                if(avionVeloz.getVelPromedio()<aviones[i].getVelPromedio()){
                                    avionVeloz=aviones[i];
                                }
                            }
                            System.out.println("Avion mas veloz: "+avionVeloz);
                        }
                    break;
                case 3:System.out.println("Ingrese el identificador:");
                        String identificador=sc.next();
                        int i=0;
                        boolean encontrado=false;
                        while(i<cantidadActual&&!encontrado){
                            if(identificador.equals(aviones[i].getIdentificador())){
                                encontrado=true;
                                System.out.println("Cantidad de asientos: "+aviones[i].getCantAsientos());
                            }
                            i++;
                        }
                        if(!encontrado){
                            System.out.println("El avion no existe.");
                        }
                    break;
                case 4:System.out.println("La empresa tiene "+cantidadActual+" aviones.");
                break;
                case 5:int j=0;
                        double suma=0;
                        while(j<cantidadActual){
                            suma+=aviones[j].getVelPromedio();
                            j++;
                        }
                        System.out.println("Promedio: "+(suma/cantidadActual));
                break;
                default:
                    break;
            }
        }
    }
}
