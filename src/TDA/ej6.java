package TDA;
import java.util.Scanner;
public class ej6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Receta r1=new Receta(10);
        Ingrediente ing1=new Ingrediente("Huevo",2,"Unidades");
        r1.agregar(ing1);

        int opcion=-1;
        while(opcion!=0){
            System.out.println("Elija una opcion:");
            System.out.println("1-Listar ingredientes.");
            System.out.println("2-Verificar si un ingrediente es necesario.");
            System.out.println("3-Agregar ingrediente.");
            System.out.println("0-Salir.");
            opcion=sc.nextInt();

            switch (opcion) {
                case 1:r1.listarIngredientes();
                    
                    break;
                case 2:System.out.println("Ingrese el ingrediente a buscar:");
                        String nombre=sc.next();
                        boolean existe=r1.verificarIngrediente(nombre);
                        if(existe){
                            System.out.println("El ingrediente es necesario");
                        }else{
                            System.out.println("El ingrediente no es necesario");
                        }
                    break;
                case 3:System.out.println("Ingrese el nombre:");
                        String nomb=sc.next();
                        System.out.println("Ingrese la cantidad:");
                        double cant=sc.nextDouble();
                        System.out.println("Ingrese la unidad de medida:");
                        String uni=sc.next();
                        Ingrediente nuevoIngrediente=new Ingrediente(nomb,cant,uni);
                        boolean exito=r1.agregar(nuevoIngrediente);
                        if(exito){
                            System.out.println("El ingrediente se agrego con exito.");
                        }else{
                            System.out.println("El ingrediente no pudo guardarse.");
                        }
                    break;
                default:opcion=0;
                    break;
            }
        }
    }
}
