package TDA;

public class Socio {
    private int codigo;
    private String nombre;
    private String apellido;
    private int edad;
    private int victorias;
    private double record;

    public Socio(int unCodigo){
        this.codigo=unCodigo;
    }
    public Socio(int unCodigo, String unNombre,String unApellido, int unaEdad, int lasVictorias, int elRecord){
        this.codigo=unCodigo;
        this.nombre=unNombre;
        this.apellido=unApellido;
        this.edad=unaEdad;
        this.victorias=lasVictorias;
        this.record=elRecord;
    }
    public int getCodigo(){
        return this.codigo;
    }
    public String getNombre(){
        return this.nombre;
    }
    public String getApellido(){
        return this.apellido;
    }
    public int getEdad(){
        return this.edad;
    }
    public int getVictorias(){
        return this.victorias;
    }
    public double getRecord(){
        return this.record;
    }
    public void setNombre(String unNombre){
        this.nombre=unNombre;
    }
    public void setApellido(String unApellido){
        this.apellido=unApellido;
    }
    public void setEdad(int unaEdad){
        this.edad=unaEdad;
    }
    public void setVictorias(int lasVictorias){
        this.victorias=lasVictorias;
    }
    public void setRecord(double elRecord){
        this.record=elRecord;
    }
    public String toString(){
        return "Codigo de socio: "+this.codigo+" Nombre y apellido: "+this.nombre+" "+this.apellido+" Edad: "+this.edad+" Victorias: "+this.victorias+" Record: "+this.record;
    }
    public boolean equals(Socio otroSocio){
        return (this.codigo==otroSocio.codigo);
    }
}
