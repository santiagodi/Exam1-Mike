public class Personaje {
    private String nombre;
    private Integer poder;

    public Personaje(String nombre, Integer poder){
        this.nombre = nombre;
        this.poder = poder;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public Integer getPoder() {
        return poder;
    }

    public void setPoder(Integer poder){
        this.poder = poder;
    }

    public void mostrarInfo() {
        System.out.println("Personaje " + nombre + " con un poder de " + poder);
    }
}
