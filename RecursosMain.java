package Casadelibro;

public class RecursosMain {
    public static void main(String[] args) {
        Recursos libro1 = new Recursos("el perro ladra","brad vela",2025);
        Recursos libro2 = new Recursos("el gato dice miau","maurico alva",2025);
        Recursos libro3 = new Recursos("chancho con huevo","renzo paul",2025);

        libro1.mostarInfo();
        System.out.println("================================================");
        Libro actor1 = new Libro("soy una bebe","renzo mayli",1999,"masculino",25);
        actor1.mostrarInfo();

        System.out.println("muestra la cantidad de libro: " + Recursos.contadorObjetos);




    }
}
