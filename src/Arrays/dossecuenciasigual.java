package Arrays;
import java.util.Locale;
import java.util.Scanner;

public class dossecuenciasigual {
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

        int nombres2 = sc.nextInt();
        int[] sequencia2 = new int[nombres2];
        int j = 0;

        while (j < nombres2) {
            sequencia2[j] = sc.nextInt();
            j++;
        }

        int k = 0;
        int cont = 0;

        while (k < nombres && nombres == nombres2) {
            if (sequencia[k] == sequencia2[k]) {
                cont++;
            }
            if (cont == nombres) {
                System.out.println(true);
                return;
            }
            k++;
        }
        System.out.println(false);
    }
}