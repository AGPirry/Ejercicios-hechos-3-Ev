package EjBBDD1;

import EjBBDD1.Libros;
import EjBBDD1.LibrosDAO;

public class Main {
    public static void main(String[] args) {
        LibrosDAO dao = new LibrosDAO();
        dao.crearTabla();

        dao.insertar(new Libros(0, "Juan Pérez", 30));
        dao.insertar(new Libros(0, "Ana López", 25));

        System.out.println("Lista de personas:");
        for (Libros l : dao.obtenerTodas()) {
            System.out.println(l.getId_libro() + ": " + l.getTitulo() + " - " + l.getAutor() + "Año: " + l.getAnio());
        }

        dao.actualizar(1, "Juan Pérez Actualizado", 31);
        dao.eliminar(2);
    }
}
