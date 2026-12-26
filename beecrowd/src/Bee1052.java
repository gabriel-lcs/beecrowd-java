import java.io.IOException;
import java.util.Scanner;

public class Bee1052 {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int num = scanner.nextInt();

        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};

        if (num >= 0 && num <= 12){
            System.out.println(months[num - 1]);
        }

        scanner.close();

    }

}