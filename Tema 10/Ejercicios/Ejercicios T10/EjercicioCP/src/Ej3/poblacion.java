package Ej3;

public class poblacion {

    private String nombre;
    private String codigoPostal;
    private String id;

    public poblacion(String nombre, String codigoPostal, String id) {
        this.nombre = nombre;
        this.codigoPostal = codigoPostal;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "{" + "nombre='" + nombre + '\'' + ", codigoPostal=" + codigoPostal + ", id=" + id + '}';
    }
}


