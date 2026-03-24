
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //programas não são alterados, são refatorados

        Scanner sc = new Scanner(System.in);

        double RAIO, VOLUME, PI;

        RAIO = sc.nextDouble();
        PI = 3.14159;

        VOLUME = 4.0/3 * PI * RAIO * RAIO * RAIO;
        System.out.printf("VOLUME = %.3f\n", VOLUME);

    }
}
