import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Bee1064 {

    public static void main(String[] args) throws IOException {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        Double[] numbers = new Double[6];

        for (int i = 0; i < 6; i++) {
            numbers[i] = scanner.nextDouble();
        }

        int positivos = 0;
        double soma = 0;
        for (Double number : numbers){
            if(number > 0){
                positivos ++;
                soma += number;
            }
        }

        System.out.printf("%d valores positivos%n", positivos);
        System.out.printf("%.1f%n", (soma / positivos));

        scanner.close();

    }

}