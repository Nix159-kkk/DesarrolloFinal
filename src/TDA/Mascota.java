package TDA;

public class Mascota {
    private int codigo;
    private String nombre;
    private double peso;
    private int edad;

    public Mascota(int unCodigo){
        codigo=unCodigo;
    }
    public Mascota(int unCodigo, String unNombre, double unPeso, int unaEdad){
        codigo=unCodigo;
        nombre=unNombre;
        peso=unPeso;
        edad=unaEdad;
    }
    public void setNombre(String unNombre){
        this.nombre=unNombre;
    }
    public void setPeso(double unPeso){
        this.peso=unPeso;
    }
    public void setEdad(int unaEdad){
        this.edad=unaEdad;
    }
    public int getCodigo(){
        return this.codigo;
    }
    public String getNombre(){
        return this.nombre;
    }
    public double getPeso(){
        return this.peso;
    }
    public int getEdad(){
        return this.edad;
    }
    public String toString(){
        return "Codigo: "+this.codigo+" Nombre: "+this.nombre+" Peso: "+this.peso+" Edad: "+this.edad;
    }
    public boolean equals(Mascota otraMascota){
        return this.codigo==otraMascota.codigo;
    }
    
}
