package TDA;

public class Fecha {
    private int dia;
    private int mes;
    private int año;

    public Fecha(int unDia, int unMes, int unAño){
        this.dia=unDia;
        this.mes=unMes;
        this.año=unAño;
    }

    public void setDia(int unDia){
        this.dia=unDia;
    }
    public void setMes(int unMes){
        this.mes=unMes;
    }
    public void setAño(int unAño){
        this.año=unAño;
    }
    public int getDia(){
        return this.dia;
    }
    public int getMes(){
        return this.mes;
    }
    public int getAño(){
        return this.año;
    }
    public String toString(){
        return this.dia+"/"+this.mes+"/"+this.año;
    }
    public boolean equals(Fecha otraFecha){
        return (this.dia==otraFecha.dia&&this.mes==otraFecha.mes&&this.año==otraFecha.año);
    }
}
