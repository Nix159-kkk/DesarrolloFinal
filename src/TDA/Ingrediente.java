package TDA;

public class Ingrediente {
    private String nombre;
    private double cantidad;
    private String unidadMedida;

    public Ingrediente(String unNombre, double unaCantidad, String unaUnidad){
        this.nombre=unNombre;
        this.cantidad=unaCantidad;
        this.unidadMedida=unaUnidad;
    }
    public void setNombre(String unNombre){
        this.nombre=unNombre;
    }
    public void setCantidad(double unaCantidad){
        this.cantidad=unaCantidad;
    }
    public void setUnidadMedida(String unaUnidad){
        this.unidadMedida=unaUnidad;
    }
    public String getNombre(){
        return this.nombre;
    }
    public double getCantidad(){
        return this.cantidad;
    }
    public String getUnidadMedida(){
        return this.unidadMedida;
    }
    public String toString(){
        return "Nombre: "+this.nombre+" Cantidad: "+this.cantidad+" "+this.unidadMedida;
    }
    public boolean equals(Ingrediente otroIngrediente){
        return this.nombre==otroIngrediente.nombre;
    }
}
