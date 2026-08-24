package TDA;
import java.util.Scanner;
public class ej10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Producto[] productos=new Producto[5];
        productos[0]=new Producto(678, "Harina",1500,20 );
        productos[1]=new Producto(111, "Manteca",3000,50 );
        productos[2]=new Producto(456, "Pan de salvado",5000,100 );
        int cantidadActual=3;

        System.out.println("Ingrese el codigo.");
        int cod=sc.nextInt();
        System.out.println("Ingrese una descripcion.");
        String desc=sc.next();
        System.out.println("Ingrese el precio por kilo.");
        double costo=sc.nextDouble();
        System.out.println("Ingrese la cantidad en stock (kilos).");
        double cant=sc.nextDouble();
        productos[cantidadActual]=new Producto(cod,desc,costo,cant);
        System.out.println("Descripcion: "+productos[cantidadActual].getDescripcion());
        System.out.println("Ingrese la cantidad a calcular.");
        double calculo=sc.nextDouble();
        System.out.println("Costo final:"+productos[cantidadActual].calcularCosto(calculo));
        System.out.println("Ingrese el stock a reducir:");
        double reduccion=sc.nextDouble();
        productos[cantidadActual].restarStock(reduccion);
        System.out.println("Stock final: "+productos[cantidadActual].getCantidad());
        cantidadActual++;
                        
    }
}
