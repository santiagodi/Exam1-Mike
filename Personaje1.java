public class Personaje1 extends Personaje {
    private Integer velocidad;

    public Personaje1(String nombre, Integer poder){
        super(nombre, poder);
    }

    public void setVelocidad(Integer velocidad){
        this.velocidad = velocidad;
    }

    @Override
    public void mostrarInfo() {
        String mensaje;
        if (velocidad >= 800) {
            mensaje = "Es muy veloz y puede correr a velocidades de 300k/h";
        } else if (velocidad >= 400) {
            mensaje = "Es bastante veloz y puede correr a velocidades de 200k/h";
        } else {
            mensaje = "No es muy veloz pero puede correr a velocidades de 100k/h";
        }

        System.out.println(getNombre() + " tiene un poder de " + getPoder() + "/1000, y su habilidad secreta es la VELOCIDAD de " + velocidad + "/1000 y " + mensaje);
    }
}
