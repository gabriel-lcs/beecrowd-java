import java.io.IOException;
import java.util.Scanner;

public class Bee1065 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];

        int par = 0;
        for (int i = 0; i < 5; i++) {
            numbers[i] = scanner.nextInt();

            if(numbers[i] % 2 == 0){
                par ++;
            }
        }

        System.out.printf("%d valores pares%n", par);

        scanner.close();

    }

}