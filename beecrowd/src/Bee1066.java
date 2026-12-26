import java.io.IOException;
import java.util.Scanner;

public class Bee1066 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];

        int par = 0, impar = 0, positivo = 0, negativo = 0;
        for (int i = 0; i < 5; i++) {
            numbers[i] = scanner.nextInt();

            if (numbers[i] % 2 == 0){
                par ++;
            } else {
                impar ++;
            }

            if (numbers[i] > 0) {
                positivo ++;
            } else if(numbers[i] < 0){
                negativo ++;
            }
        }

        System.out.printf("%d valor(es) par(es)%n", par);
        System.out.printf("%d valor(es) impar(es)%n", impar);
        System.out.printf("%d valor(es) positivo(s)%n", positivo);
        System.out.printf("%d valor(es) negativo(s)%n", negativo);

        scanner.close();

    }

}