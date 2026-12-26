import java.io.IOException;

public class Bee1097 {

    public static void main(String[] args) throws IOException {

        for (int i = 1; i <= 9; i += 2) {
            for (int j = 6; j >= 4; j--) {
                System.out.printf("I=%d J=%d%n", i, i + j);
            }
        }

    }

}