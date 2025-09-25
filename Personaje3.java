public class Personaje3 extends Personaje {
    private Integer fuerza;

    public Personaje3(String nombre, Integer poder){
        super(nombre, poder);
    }

    public void setFuerza(Integer fuerza){
        this.fuerza = fuerza;
    }

    @Override
    public void mostrarInfo() {
        String mensaje;
        if (fuerza >= 800) {
            mensaje = "Siendo descomunalmente fuerte tanto que es capaz de levantar hasta 1t";
        } else if (fuerza >= 400) {
            mensaje = "tiene una fuerza increible y es capaz de levantar 700kg ";
        } else {
            mensaje = "posee una buena fuerza y puede lavantar 500kg";
        }

        System.out.println("El personaje " + getNombre() + " con un poder de " + getPoder() + "/1000, " + "tiene FUERZA de " + fuerza + "/1000 y " + mensaje);
    }
}
