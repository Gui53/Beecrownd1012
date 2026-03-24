
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //programas não são alterados, são refatorados
        Scanner sc = new Scanner(System.in);

        double A, B, C, AT, AC, ATP, AQ, AR, PI = 3.14159;

        A = sc.nextDouble();
        B = sc.nextDouble();
        C = sc.nextDouble();

        AT = A * C / 2;
        AC = PI * C * C;
        ATP = (A + B) * C / 2;
        AQ = B * B;
        AR = A * B;

        System.out.printf("TRIANGULO: %.3f\n", AT);
        System.out.printf("CIRCULO: %.3f\n", AC);
        System.out.printf("TRAPEZIO: %.3f\n", ATP);
        System.out.printf("QUADRADO: %.3f\n", AQ);
        System.out.printf("RETANGULO: %.3f\n", AR);

    }
}
