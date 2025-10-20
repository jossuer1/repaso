public class Cancion {
    private String titulo;
    private int duracion;
    private int reproducciones;

    public Cancion(){
        titulo="";
        duracion=0;
        reproducciones=0;
    }
    public Cancion(String titulo,int duracion,int reproducciones){
        this.titulo=titulo;
        this.duracion=duracion;
        this.reproducciones=reproducciones;
    }
    public String getTitulo() {
        return titulo;
    }

    public int getDuracion() {
        return duracion;
    }

    public int getReproducciones() {
        return reproducciones;
    }

    //Crear un método `reproducir()` en `Cancion` que aumente en uno las reproducciones.

    public void reproducir(){
        this.reproducciones +=1;
    }

}
