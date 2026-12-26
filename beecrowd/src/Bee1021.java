import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Bee1021 {

    public static void main(String[] args) throws IOException {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double num = scanner.nextDouble();

        int dinheiroNotas = (int) num;
        int dinheiroMoedas = (int) ((num - dinheiroNotas) * 100);

        System.out.println("NOTAS:");
        System.out.printf("%d nota(s) de R$ 100.00%n", dinheiroNotas / 100);
        dinheiroNotas %= 100;
        System.out.printf("%d nota(s) de R$ 50.00%n", dinheiroNotas / 50);
        dinheiroNotas %= 50;
        System.out.printf("%d nota(s) de R$ 20.00%n", dinheiroNotas / 20);
        dinheiroNotas %= 20;
        System.out.printf("%d nota(s) de R$ 10.00%n", dinheiroNotas / 10);
        dinheiroNotas %= 10;
        System.out.printf("%d nota(s) de R$ 5.00%n", dinheiroNotas / 5);
        dinheiroNotas %= 5;
        System.out.printf("%d nota(s) de R$ 2.00%n", dinheiroNotas / 2);
        dinheiroNotas %= 2;

        System.out.println("MOEDAS:");
        System.out.printf("%d moeda(s) de R$ 1.00%n", dinheiroNotas);
        System.out.printf("%d moeda(s) de R$ 0.50%n", dinheiroMoedas / 50);
        dinheiroMoedas %= 50;
        System.out.printf("%d moeda(s) de R$ 0.25%n", dinheiroMoedas / 25);
        dinheiroMoedas %= 25;
        System.out.printf("%d moeda(s) de R$ 0.10%n", dinheiroMoedas / 10);
        dinheiroMoedas %= 10;
        System.out.printf("%d moeda(s) de R$ 0.05%n", dinheiroMoedas / 5);
        dinheiroMoedas %= 5;
        System.out.printf("%d moeda(s) de R$ 0.01%n", dinheiroMoedas);

        scanner.close();

    }

}