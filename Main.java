import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Personaje1 p1 = new Personaje1("Alberto", 700);
        Personaje2 p2 = new Personaje2("Josefino", 600);
        Personaje3 p3 = new Personaje3("Ricardo", 500);

        System.out.print("Ingrese VELOCIDAD de Alberto (0-1000): ");
        p1.setVelocidad(sc.nextInt());

        System.out.print("Ingrese INTELIGENCIA de Josefino (0-1000): ");
        p2.setInteligencia(sc.nextInt());

        System.out.print("Ingrese FUERZA de Ricardo (0-1000): ");
        p3.setFuerza(sc.nextInt());

        System.out.println("");
        System.out.println("    PERSONAJES DEL REINO Y SUS HABILIDADES");
        p1.mostrarInfo();
        p2.mostrarInfo();
        p3.mostrarInfo();

        sc.close();
    }
}
