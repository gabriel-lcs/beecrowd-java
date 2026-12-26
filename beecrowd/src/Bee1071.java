import java.io.IOException;
import java.util.Scanner;

public class Bee1071 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();
        int y = scanner.nextInt();

        int maior = x;
        int menor = y;
        if (y > x){
            maior = y;
            menor = x;
        }

        int sumImpar = 0;
        for (int i = menor + 1; i < maior; i++) {
            if (i % 2 != 0){
                sumImpar += i;
            }
        }

        System.out.println(sumImpar);

        scanner.close();

    }

}