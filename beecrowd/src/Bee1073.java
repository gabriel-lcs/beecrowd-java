import java.io.IOException;
import java.util.Scanner;

public class Bee1073 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();

        for (int i = 1; i <= x; i++) {
            if (i % 2 == 0){
                System.out.printf("%d^2 = %d%n", i, i * i);
            }
        }

        scanner.close();

    }

}