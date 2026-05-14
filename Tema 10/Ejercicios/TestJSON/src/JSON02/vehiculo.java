package JSON02;

public class vehiculo {
    public String marca;
    public String modelo;
    public int anio;
    public String color;
    public int precio;


    public String getMarca(){
        return marca;
    }
    public void setMarca(String marca){
        this.marca=marca;
    }
    public String getModelo(){
        return modelo;
    }
    public void setModelo(String modelo){
        this.modelo=modelo;
    }
    public int getAnio(){
        return anio;
    }
    public void setAnio(int anio){
        this.anio=anio;
    }
    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color=color;
    }
    public int getPrecio(){
        return precio;
    }
    public void setPrecio(int precio){
        this.precio=precio;
    }


    @Override
    public String toString() {
        return marca + " | " + modelo + " | " + anio + " | " + color + " | " + precio;
    }
}
