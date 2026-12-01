package Arrays;
import java.util.Locale;
import java.util.Scanner;

public class alturaminima {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int niños = sc.nextInt();
        float[] alçadas = new float[niños];
        int i = 0;
        int j = 0;

        while (i < niños) {
            alçadas[i] = sc.nextFloat();
            i++;
        }

        float alçadaminima = sc.nextFloat();

        while (alçadas.length > j) {
            System.out.println(alçadas[j] >= alçadaminima ? "SI" : "NO" );
            j++;
        }

    }
}