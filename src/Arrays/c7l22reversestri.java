package Arrays;
import java.util.Locale;
import java.util.Scanner;

public class c7l22reversestri {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        String frase = sc.nextLine();
        char[] frasechar = frase.toCharArray();
        int frasecharint = frasechar.length;
        int i = frasecharint - 1;

        while (i >= 0) {
            System.out.print(frasechar[i]);
            i--;
        }
    }
}