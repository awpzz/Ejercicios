package Arrays;
import java.util.Locale;
import java.util.Scanner;

public class igualesalultimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int nombres = sc.nextInt();
        int[] sequencia = new int[nombres];
        int i = 0;

        while (i < nombres) {
            sequencia[i] = sc.nextInt();
            i++;
        }

        int veces = 0;
        int j = 1;

        while (j < nombres) {
            if (sequencia[nombres - 1] == sequencia[j - 1]) {
                veces++;
            }
            j++;
        }
        System.out.println(veces);
    }
}