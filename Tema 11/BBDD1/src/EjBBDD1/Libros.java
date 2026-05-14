package EjBBDD1;

public class Libros {
    private int id_libro;
    private String titulo;
    private String autor;
    private int anio;

    public Libros(int id_libro, String titulo, String autor, int anio) {
        this.id_libro = id_libro;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
    }

    public int getId_libro() {
        return id_libro;
    }

    public void setId_libro(int id_libro) {
        this.id_libro = id_libro;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
}
