package TDA;
import java.util.Scanner;
import TDA.Terreno;
public class ej7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Terreno[] terrenos=new Terreno[10];
        
        int cantidadActual=0;
        int opcion=-1;

        while(opcion!=0){
            System.out.println("Elija una opcion:");
            System.out.println("1-Cargar nuevo terreno.");
            System.out.println("2-Mostrar todos los terrenos.");
            System.out.println("3-Encontrar el terreno mas grande.");
            System.out.println("4-Mostrar dimensiones de un terreno.");
            System.out.println("5-Mostrar los datos de cada terreno en una manzana.");
            System.out.println("6-Mostrar el precio de cada terreno.");
            System.out.println("0-Salir.");
            opcion=sc.nextInt();

            switch (opcion) {
                case 1: if(cantidadActual<terrenos.length){
                    System.out.println("Ingrese el codigo del terreno: ");
                    int cod=sc.nextInt();
                    System.out.println("Ingrese la base: ");
                    double base=sc.nextDouble();
                    System.out.println("Ingrese la altura: ");
                    double altura=sc.nextDouble();
                    System.out.println("Ingrese el numero de manzana: ");
                    int manz=sc.nextInt();
                    terrenos[cantidadActual]=new Terreno(cod,base,altura,manz);
                    cantidadActual++;

                }else{
                    System.out.println("Error al cargar.");
                }
                    
                    break;
                case 2:if(cantidadActual==0){
                    System.out.println("No hay terrenos cargados.");
                }else{
                    for(int i=0;i<cantidadActual;i++){
                        System.out.println(terrenos[i]);
                    }
                }
                case 3:if(cantidadActual==0){
                    System.out.println("No hay terrenos cargados.");

                }else{
                    Terreno terrenoMayor=terrenos[0];
                    for(int i=0;i<cantidadActual;i++){
                        if(terrenos[i].superficie()>terrenoMayor.superficie()){
                            terrenoMayor=terrenos[i];
                        }
                    }
                    System.out.println("Terreno mayor: "+terrenoMayor+ " Superficie mayor: "+terrenoMayor.superficie());
                }   
                    break;
                    case 4:if(cantidadActual==0){
                        System.out.println("No hay terrenos cargados.");
                    }else{
                        System.out.println("Ingrese el codigo del terreno.");
                        int cod=sc.nextInt();
                        int i=0;
                        boolean encontrado=false;
                        while(!encontrado&&i<cantidadActual){
                            if(terrenos[i].getCodigo()==cod){
                                encontrado=true;
                                System.out.println("Dimensiones: "+terrenos[i].getBase()+"X"+terrenos[i].getAltura());
                            }
                            i++;
                        }
                        if(!encontrado){
                            System.out.println("El terreno no existe.");
                        }
                    }
                        break;
                    case 5:if(cantidadActual==0){
                        System.out.println("No hay terrenos cargados.");
                    }else{
                        System.out.println("Ingrese el numero de manzana.");
                        int manz=sc.nextInt();
                        int i=0;
                        while(i<cantidadActual){
                            if(terrenos[i].getManzana()==manz){
                                System.out.println(terrenos[i]);
                            }
                            i++;
                        }

                    }
                    break;
                    case 6:System.out.println("Ingrese el valor del metro cuadrado: ");
                            double precio=sc.nextDouble();
                            int i=0;
                            while(i<cantidadActual){
                                System.out.println("Valores: "+terrenos[i].valorM2(precio));
                                i++;
                            }
                    break;
                default:opcion=0;
                    break;
            }
        }
    }
}
