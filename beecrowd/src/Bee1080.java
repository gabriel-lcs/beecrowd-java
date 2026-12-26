import java.io.IOException;
import java.util.Scanner;

public class Bee1080 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[100];

        for (int i = 0; i < 100; i++) {
            numbers[i] = scanner.nextInt();
        }

        int maior = numbers[0], pos = 0;
        for (int i = 0; i < 100; i++) {
            if (numbers[i] > maior){
                maior = numbers[i];
                pos = i;
            }
        }

        System.out.println(maior);
        System.out.println(pos + 1);

        scanner.close();

    }

}