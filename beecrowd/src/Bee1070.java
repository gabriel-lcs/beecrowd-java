import java.io.IOException;
import java.util.Scanner;

public class Bee1070 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();

        if (x % 2 == 0){
            x ++;
        }
        for (int i = 1; i < 7; i++) {
            System.out.println(x);
            x += 2;
        }

        scanner.close();

    }

}