public class Artista {
    private String nombre;
    private String genero;
    private int seguidores;

    public Artista(){
        this.nombre="";
        this.genero="";
        this.seguidores= 0;
    }
    public Artista(String nombre,String genero,int seguidores){
        setNombre(nombre);
        setGenero(genero);
        setSeguidores(seguidores);
    }

    public void setNombre(String nombre){
        if(nombre != null && !nombre.isEmpty()){
            this.nombre=nombre;
        }else{
            System.out.printf("Nombre no valido");
        }
    }

    public void setGenero(String genero){
        if(genero != null && !genero.isEmpty()){
            this.genero=genero;
        }else{
            System.out.printf("Genero no valido");
        }
    }
    public void setSeguidores(int seguidores){
        if (seguidores>=0){
            this.seguidores=seguidores;
        }else {
            System.out.printf("los seguidores no pueden ser negativos");
        }
    }
    public void ganarSeguidores(int cantidad){
        if (cantidad > 0) {
            this.seguidores += cantidad;
        } else {
            System.out.println("Cantidad no válida");
        }
    }

    public String getNombre(){
        return nombre;
    }

    public String getGenero(){
        return genero;
    }
    public int getSeguidores(){
        return seguidores;
    }

    public void mostrarPerfil(){
        System.out.printf("Nombre: "+getNombre()
                +"\nGenero: "+getGenero()+
                "\nSeguidores: "+getSeguidores());
    }

}
