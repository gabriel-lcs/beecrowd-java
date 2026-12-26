import java.io.IOException;
import java.util.Scanner;

public class Bee1061 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        scanner.next();
        int w1 = scanner.nextInt();
        int x1 = scanner.nextInt();
        scanner.next();
        int y1 = scanner.nextInt();
        scanner.next();
        int z1 = scanner.nextInt();

        scanner.next();
        int w2 = scanner.nextInt();
        int x2 = scanner.nextInt();
        scanner.next();
        int y2 = scanner.nextInt();
        scanner.next();
        int z2 = scanner.nextInt();

        int dia = 0;
        int hora = 0;
        int minuto = 0;
        int segundo = 0;

        int tempo = (w2 * 86400 + x2 * 3600 + y2 * 60 + z2) - (w1 * 86400 + x1 * 3600 + y1 * 60 + z1);

        System.out.printf("%d dia(s)%n", tempo / 86400);
        tempo %= 86400;
        System.out.printf("%d hora(s)%n", tempo / 3600);
        tempo %= 3600;
        System.out.printf("%d minuto(s)%n", tempo / 60);
        tempo %= 60;
        System.out.printf("%d segundo(s)%n", tempo);

        scanner.close();

    }

}