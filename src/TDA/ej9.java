package TDA;
import java.util.Scanner;
public class ej9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Socio[] socios=new Socio[10];
        socios[0]=new Socio(1234,"Pedro","Juls",22,7,200);
        socios[1]=new Socio(5678,"Juan","Castillo",60,30,400);
        mayorGanador(socios);
        mayorPuntaje(socios);

    }
    public static void mayorGanador(Socio[] socios){
        int i=0;
        if(socios[i].getVictorias()<socios[i+1].getVictorias()){
            System.out.println("Más victorias: "+socios[i+1]);
        }else{
            System.out.println("Más victorias: "+socios[i]);
        }
    }
    public static void mayorPuntaje(Socio[] socios){
        int i=0;
        if(socios[i].getRecord()<socios[i+1].getRecord()){
            System.out.println("Mayor puntaje de "+socios[i+1]+" es "+socios[i+1].getRecord());
        }else{
            System.out.println("Mayor puntaje de "+socios[i]+" es "+socios[i].getRecord());
        }
    }

}
