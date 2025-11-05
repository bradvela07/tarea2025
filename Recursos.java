package Casadelibro;

public class Recursos {
     private String titulo;
     private String autor;
     private int edadPublicacion;

     public static int contadorObjetos = 0;

    public Recursos(String titulo, String autor, int edadPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.edadPublicacion = edadPublicacion;
        contadorObjetos++;
    }
    public void mostarInfo(){
        System.out.println("Titulo: "+ titulo +", Autor: " + "Edad: " +edadPublicacion);
    }
    public void prestar(){
        System.out.println(titulo+" ha sido prestada.");
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getEdadPublicacion() {
        return edadPublicacion;
    }

    public void setEdadPublicacion(int edadPublicacion) {
        this.edadPublicacion = edadPublicacion;
    }

    @Override
    public String toString() {
        return "Recursos{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", edadPublicacion=" + edadPublicacion +
                '}';
    }
}




