import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Bee1079 {

    public static void main(String[] args) throws IOException {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int num = scanner.nextInt();

        for (int i = 0; i < num; i++) {
            double n1 = scanner.nextDouble();
            double n2 = scanner.nextDouble();
            double n3 = scanner.nextDouble();

            double media = ((n1 * 2) + (n2 * 3) + (n3 * 5)) / 10;

            System.out.printf("%.1f%n", media);
        }

        scanner.close();

    }

}