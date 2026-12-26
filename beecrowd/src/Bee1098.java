import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Locale;

public class Bee1098 {

    public static void main(String[] args) throws IOException {

        Locale.setDefault(Locale.US);

        DecimalFormat df = new DecimalFormat("0.##");

        for (double i = 0; i < 2; i += 0.2) {
            for (double j = 1; j <= 3; j++) {
                System.out.printf("I=%s J=%s%n", df.format(i), df.format(j + i));
            }
        }

    }

}