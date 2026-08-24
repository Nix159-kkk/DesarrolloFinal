package TDA;

public class Producto {
    private int codigo;
    private String descripcion;
    private double precio;
    private double cantidad;

    public Producto(int unCodigo){
        this.codigo=unCodigo;
    }
    public Producto(int unCodigo, String unaDescripcion, double unPrecio, double unaCantidad){
        this.codigo=unCodigo;
        this.descripcion=unaDescripcion;
        this.precio=unPrecio;
        this.cantidad=unaCantidad;
    }
    public int getCodigo(){
        return this.codigo;
    }
    public String getDescripcion(){
        return this.descripcion;
    }
    public double getPrecio(){
        return this.precio;
    }
    public double getCantidad(){
        return this.cantidad;
    }
    public void setDescripcion(String unaDescripcion){
        this.descripcion=unaDescripcion;
    }
    public void setPrecio(double unPrecio){
        this.precio=unPrecio;
    }
    public void setCantidad(double unaCantidad){
        this.cantidad=unaCantidad;
    }
    public String toString(){
        return "Codigo:"+this.codigo+" Descripcion:"+this.descripcion+" Precio por kilo:"+this.precio+" Cantidad en stock (kilos):"+this.cantidad;
    }
    public boolean equals(Producto otroProducto){
        return this.codigo==otroProducto.codigo;
    }
    public double calcularCosto(double unaCant){
        return unaCant*precio;
    }
    public void restarStock(double otraCantidad){
        if(otraCantidad>this.cantidad){
            System.out.println("No fue posible restar la cantidad.");
        }else{
            this.cantidad=this.cantidad-otraCantidad;
        }
    }
}
