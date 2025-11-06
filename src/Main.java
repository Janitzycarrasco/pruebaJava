
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int numero = 0;

        System.out.println("¡Hola mundo desde GitHub Codespaces! 👋");

        while (numero != 3) {
            System.out.println("ingresa un numero (ingresa 3 para salir): ");
            numero = sc.nextInt();
        }

        System.out.println("Se ingresó 3 — programa finalizado.");
        sc.close();
    }
}