import java.io.IOException;
import java.util.Scanner;

public class Bee1075 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int num = scanner.nextInt();

        for (int i = 1; i < 10000; i++) {
            if (i % num == 2){
                System.out.println(i);
            }
        }

        scanner.close();

    }

}