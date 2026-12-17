public class Libro {

    private String t;
    private String autor;
    private String isbn;
    // numero de paginas
    private int anyo;
    private boolean prestado;

    public Libro(String t, String autor, String isbn, int anyo) {
        this.t = t;
        this.autor = autor;
        this.isbn = isbn;
        this.anyo = anyo;
        this.prestado = false;
    }

    public String getT() {
        return t;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getAnyo() {
        return anyo;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }
}
