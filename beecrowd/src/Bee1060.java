import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Bee1060 {

    public static void main(String[] args) throws IOException {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        Double[] numbers = new Double[6];

        for (int i = 0; i < 6; i++) {
            double number = scanner.nextDouble();
            numbers[i] = number;
        }

        int positivos = 0;
        for (Double number : numbers){
            if (number >= 0){
                positivos++;
            }
        }

        System.out.printf("%d valores positivos%n", positivos);

        scanner.close();

    }

}