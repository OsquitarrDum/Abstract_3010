public class Main {
    public static void main(String[] args) {
        LibroImpreso libro = new LibroImpreso("Oscar Ome", "Programación I", 12);
        libro.mostrarInfo();
        libro.prestar();
        libro.abrir();
        libro.cerrar();
        libro.devolver();
    }
}