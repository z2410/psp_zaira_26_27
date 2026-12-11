public class Libro {

    String titulo;
    boolean completado;

    public Libro(String titulo) {
        this.titulo = titulo;
    }

    public Libro(boolean completado) {
        this.completado = completado;
    }

    public boolean isCompletado() {
        return completado;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setCompletado(boolean completado) {
        this.completado = completado;
    }
}
