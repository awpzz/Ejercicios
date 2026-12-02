package Arrays;
import java.util.Locale;
import java.util.Scanner;

public class buscarlletres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        String frase = sc.nextLine();
        char letra = sc.next().charAt(0);
        char[] frasechar = frase.toCharArray();
        int frasecharint = frasechar.length;
        int i = 0;
        int veces = 0;

        while (i < frasecharint) {
            int frasecharval = frasechar[i];
            if (frasecharval == letra) {
                veces++;
            }
            i++;
        }
        System.out.println(veces);
    }
}