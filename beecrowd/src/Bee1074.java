import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Bee1074 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();

        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < x; i++) {
            numbers.add(scanner.nextInt());
        }

        for (int num : numbers) {
            if (num == 0){
                System.out.println("NULL");
                continue;
            }

            if (num % 2 == 0){
                System.out.print("EVEN ");
            } else {
                System.out.print("ODD ");
            }

            if (num > 0){
                System.out.print("POSITIVE");
            } else{
                System.out.print("NEGATIVE");
            }

            System.out.println();
        }

        scanner.close();

    }

}