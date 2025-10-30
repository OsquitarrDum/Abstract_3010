public abstract class Libro {
    protected String titulo;
    protected String autor;

    public Libro() {
    }

    public Libro(String autor, String titulo) {
        this.autor = autor;
        this.titulo = titulo;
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

    // MÉTODO CONCRETO

    public void prestar(){
        System.out.println("El libro se ha prestado.");
    }

    public void devolver(){
        System.out.println("EL libro se ha devuelto.");
    }

    public abstract void mostrarInfo();
}
