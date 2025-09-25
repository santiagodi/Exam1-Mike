public class Personaje2 extends Personaje {
    private Integer inteligencia;

    public Personaje2(String nombre, Integer poder){
        super(nombre, poder);
    }

    public void setInteligencia(Integer inteligencia){
        this.inteligencia = inteligencia;
    }

    @Override
    public void mostrarInfo() {
        String mensaje;
        if (inteligencia >= 800) {
            mensaje = "simplemente posee una inteligencia fuera de lo normal";
        } else if (inteligencia >= 400) {
            mensaje = "tiene una inteligencia destacada siendo capaz de resolver problemas facilmente";
        } else {
            mensaje = "su inteligencia es un poco mas sobresaliente de lo normal";
        }

        System.out.println(getNombre() + " tiene un poder de " + getPoder() + "/1000, y su habilidad secreta es la INTELIGENCIA de " + inteligencia + "/1000 y " + mensaje);
    }
}
