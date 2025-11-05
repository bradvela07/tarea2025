package Casadelibro;

public class Libro  extends  Recursos{
    private String genero;
    private int numPaginas;

    public Libro(String titulo, String autor, int edadPublicacion, String genero, int numPaginas) {
        super(titulo, autor, edadPublicacion);
        this.genero = genero;
        this.numPaginas = numPaginas;
    }
    public void mostrarInfo(){
        super.mostarInfo();
        System.out.println("estoy leyendo el numero de pagina : "+numPaginas);
        System.out.println("es un libro de genero masculino : "+genero);
    }
}
