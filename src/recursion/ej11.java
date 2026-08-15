package recursion;

/*Diseñar e implementar un algoritmo recursivo que dado un arreglo de números realice dos 
sumas separadas, por un lado los números en las posiciones pares y por el otro las posiciones 
impares. */
public class ej11 {
    public static void main(String[] args) {
        int[] numeros={1,2,3,4,5,6,7};
        System.out.println("Suma par: "+sumaPar(numeros, 0));
        System.out.println("Suma impar: "+sumaImpar(numeros, 1));

    }
    public static int sumaPar(int[]numeros,int posPar){
        int sumaPar=0;
        if(posPar<numeros.length){
            sumaPar+=numeros[posPar];
            sumaPar+=sumaPar(numeros, posPar+2);
        }
        return sumaPar;
    }
    public static int sumaImpar(int[]numeros,int posImpar){
        int sumaImpar=0;
        if(posImpar<numeros.length){
            sumaImpar+=numeros[posImpar];
            sumaImpar+=sumaPar(numeros, posImpar+2);
        }
        return sumaImpar;
    }
}
