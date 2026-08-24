package MetodosOrdenamiento;
import java.util.Scanner;
public class ej1 {
    public static void main(String[] args) {

        int[] arreglo={1,2,5,7,2,3,4};
    }
    public boolean busquedaSecuencial(int[] arreglo, int valor) {
    boolean encontrado = false;
    
    if (arreglo != null) {
        int i = 0;
        while (i < arreglo.length && !encontrado) {
            if (arreglo[i] == valor) {
                encontrado = true;
            }
            i++;
        }
    }
    
    return encontrado;
}
public boolean busquedaSecuencialInversa(int[] arreglo, int valor) {
    boolean encontrado = false;
    
    if (arreglo != null) {
        int i = arreglo.length - 1;
        while (i >= 0 && !encontrado) {
            if (arreglo[i] == valor) {
                encontrado = true;
            }
            i--;
        }
    }
    
    return encontrado;
}
    public boolean burbuja(int[] arreglo){
        boolean exito=false;
        int i=0,j=0;
        if(arreglo!=null){
            for(i=0;i<arreglo.length-1;i++){
                for(j=0;j<arreglo.length-1-i;j++){
                    if(arreglo[j]>arreglo[j+1]){
                        int aux=arreglo[j];
                        arreglo[j]=arreglo[j+1];
                        arreglo[j+1]=aux;
                    }
                }
            }
        exito=true;
        }
    return exito;
    }
    public boolean burbujaMejorado(int[] arreglo){
        boolean exito=false;
        if(arreglo!=null){
            boolean intercambio=true;
            int i=0;
            while(i<arreglo.length-1&&intercambio){
                intercambio=false;
                for(int j=0;j<arreglo.length-1-i;j++){
                    if(arreglo[j]>arreglo[j+1]){
                        int aux=arreglo[j];
                        arreglo[j]=arreglo[j+1];
                        arreglo[j+1]=aux;
                        intercambio=true;
                    }
                }
                i++;
            }
            exito=true;
        }
        return exito;
    }
    public boolean busquedaBinaria(int[] arreglo,int valor){
        boolean encontrado=false;
        if(arreglo!=null){
            int inicio=0;
            int fin=arreglo.length-1;
            while(inicio<=fin&&!encontrado){
                int medio=(inicio+fin)/2;
                if(arreglo[medio]==valor){
                    encontrado=true;
                }else if(arreglo[medio]<valor){
                    inicio=medio+1;
                }else{
                    fin=medio-1;
                }

            }
        }
        return encontrado;
    }
    public boolean insercion(int[] arreglo) {
    boolean exito = false;
    
    if (arreglo != null) {
        int n = arreglo.length;
        for (int i = 1; i < n; i++) {
            int aux = arreglo[i];
            int j = i;
            
            while (j > 0 && arreglo[j - 1] > aux) {
                arreglo[j] = arreglo[j - 1];
                j--;
            }
            arreglo[j] = aux;
        }
        exito = true;
    }
    
    return exito;
}
public boolean seleccion(int[] arreglo) {
    boolean exito = false;
    
    if (arreglo != null) {
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;
            for (int j = i + 1; j < n; j++) {
                if (arreglo[j] < arreglo[indiceMenor]) {
                    indiceMenor = j;
                }
            }
            if (indiceMenor != i) {
                int aux = arreglo[i];
                arreglo[i] = arreglo[indiceMenor];
                arreglo[indiceMenor] = aux;
            }
        }
        exito = true;
    }
    
    return exito;
}
}

