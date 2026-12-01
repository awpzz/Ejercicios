package Arrays;
import java.util.Locale;
import java.util.Scanner;

public class elultimoquesume {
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

        int j = 0;

        while (j < nombres) {
            System.out.print(sequencia[nombres - 1] + sequencia[j] + " ");
            j++;
        }
    }
}