import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Bee1094 {

    public static void main(String[] args) throws IOException {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int respostas = scanner.nextInt();

        int coelhos = 0, ratos = 0, sapos = 0;
        for (int i = 0; i < respostas; i++) {
            int quantidadeAnimais = scanner.nextInt();
            char tipoAnimal = scanner.next().charAt(0);

            if (tipoAnimal == 'C'){
                coelhos += quantidadeAnimais;
            } else if (tipoAnimal == 'R') {
                ratos += quantidadeAnimais;
            } else if (tipoAnimal == 'S') {
                sapos += quantidadeAnimais;
            }
        }

        int total = coelhos + sapos + ratos;

        System.out.printf("Total: %d cobaias%n", total);
        System.out.printf("Total de coelhos: %d%n", coelhos);
        System.out.printf("Total de ratos: %d%n", ratos);
        System.out.printf("Total de sapos: %d%n", sapos);
        System.out.printf("Percentual de coelhos: %.2f %%%n", ((double) coelhos / total) * 100);
        System.out.printf("Percentual de ratos: %.2f %%%n", ((double) ratos / total) * 100);
        System.out.printf("Percentual de sapos: %.2f %%%n", ((double) sapos / total) * 100);

        scanner.close();

    }

}