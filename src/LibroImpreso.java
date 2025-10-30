public class LibroImpreso extends Libro implements AccionesLibro{

    private int cantidadEjemplares;

    public LibroImpreso(String autor, String titulo) {
        super(autor, titulo);
    }

    public LibroImpreso(String autor, String titulo, int cantidadEjemplares) {
        super(autor, titulo);
        this.cantidadEjemplares = cantidadEjemplares;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Título: " +titulo);
        System.out.println("Autor: " +autor);
        System.out.println("Ejemplares: " +cantidadEjemplares);
    }

    @Override
    public void abrir() {
        System.out.println("El libro se abrió.");
    }

    @Override
    public void cerrar() {
        System.out.println("El libro se cerró.");
    }
}
