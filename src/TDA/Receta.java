package TDA;

public class Receta {
    private Ingrediente[] listaIngredientes;
    private int cantidad;

    public Receta(int capacidadMax){
        listaIngredientes=new Ingrediente[capacidadMax];
        cantidad=0;
    }
    public boolean agregar(Ingrediente nuevo){
        boolean exito=false;
        if(cantidad<listaIngredientes.length){
            listaIngredientes[cantidad]=nuevo;
            cantidad++;
            exito=true;
        }
        return exito;
    }
    public void listarIngredientes(){
        if(cantidad==0){
            System.out.println("La receta no tiene ingredientes.");
        }else{
            for(int i=0;i<cantidad;i++){
                String nombre=listaIngredientes[i].getNombre();
                double cantidad=listaIngredientes[i].getCantidad();
                String uni=listaIngredientes[i].getUnidadMedida();
                System.out.println(nombre+" "+cantidad+" "+uni);
            }
        }
    }
    public boolean verificarIngrediente(String nombreBuscado){
        boolean encontrado=false;
        int i=0;
        while(i<cantidad&&!encontrado){
            if(listaIngredientes[i].getNombre().equalsIgnoreCase(nombreBuscado)){
                encontrado=true;
            }
            i++;
        }
        return encontrado;
    }
}
