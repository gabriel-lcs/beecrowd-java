import java.io.IOException;
import java.util.Scanner;

public class Bee1078 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int num = scanner.nextInt();

        for (int i = 1; i <= 10 ; i++) {
            System.out.printf("%d x %d = %d%n", i, num, i * num);
        }

        scanner.close();

    }

}