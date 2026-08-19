package TDA;

public class Terreno {
    private int codigo;
    private double base;
    private double altura;
    private int manzana;

    public Terreno(int unCodigo){
        codigo=unCodigo;
    }
    public Terreno(int unCodigo, double unaBase, double unaAltura, int unaManzana){
        codigo=unCodigo;
        base=unaBase;
        altura=unaAltura;
        manzana=unaManzana;

    }
    public void setBase(double unaBase){
        this.base=unaBase;
    }
    public void setAltura(double unaAltura){
        this.altura=unaAltura;
    }
    public void setManzana(int unaManzana){
        this.manzana=unaManzana;
    }
    public int getCodigo(){
        return this.codigo;
    }
    public double getBase(){
        return this.base;
    }
    public double getAltura(){
        return this.altura;
    }
    public int getManzana(){
        return this.manzana;
    }
    public String toString(){
        return "Codigo: "+this.codigo+" Base: "+this.base+" Altura: "+this.altura+" Manzana: "+this.manzana;
    }
    public boolean equals(Terreno unTerreno){
        return this.codigo==unTerreno.codigo;
    }
    public double perimetro(){
        double perimetro=(this.base*2)+(this.altura*2);
        return perimetro;
    }
    public double superficie(){
        double superficie=this.base*this.altura;
        return superficie;
    }
    public double valorM2(double precio){
        return precio*superficie();
    }

}
