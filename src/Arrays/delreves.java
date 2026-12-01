package Arrays;
import java.util.Locale;
import java.util.Scanner;

public class delreves {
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

        int j = nombres - 1;

        while (j >= 0) {
            System.out.print(sequencia[j] + " ");
            j--;
        }
    }
}