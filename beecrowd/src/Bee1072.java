import java.io.IOException;
import java.util.Scanner;

public class Bee1072 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();

        int in = 0, out = 0;
        for (int i = 0; i < x; i++) {
            int num = scanner.nextInt();

            if (num >= 10 && num <= 20){
                in ++;
            } else {
                out ++;
            }
        }

        System.out.printf("%d in%n", in);
        System.out.printf("%d out%n", out);

        scanner.close();

    }

}