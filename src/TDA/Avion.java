package TDA;

public class Avion {
    private String identificador;
    private String modelo;
    private int cantAsientos;
    private double kmRecorridos;
    private double velPromedio;

    public Avion(String unId){
        this.identificador=unId;
    }
    public Avion(String unId, String unModelo, int unaCantAsientos, double unKm, double unaVel){
        this.identificador=unId;
        this.modelo=unModelo;
        this.cantAsientos=unaCantAsientos;
        this.kmRecorridos=unKm;
        this.velPromedio=unaVel;
    }
    public void setModelo(String unModelo){
        this.modelo=unModelo;
    }
    public void setCantAsientos(int unaCantAsientos){
        this.cantAsientos=unaCantAsientos;
    }
    public void setKmRecorridos(double unKm){
        this.kmRecorridos=unKm;
    }
    public void setVelPromedio(double unaVel){
        this.velPromedio=unaVel;
    }
    public String getIdentificador(){
        return this.identificador;
    }
    public String getModelo(){
        return this.modelo;
    }
    public int getCantAsientos(){
        return this.cantAsientos;
    }
    public double getKmRecorridos(){
        return this.kmRecorridos;
    }
    public double getVelPromedio(){
        return this.velPromedio;
    }
    public String toString(){
        return "Identificador: "+this.identificador+" Modelo: "+this.modelo+" Cantidad de asientos: "+this.cantAsientos+" Km recorridos: "+this.kmRecorridos+" Velocidad promedio: "+this.velPromedio;
    }
    public boolean equals(Avion otroAvion){
        return this.identificador==otroAvion.identificador;
    }
}
