import java.util.Arrays;
import java.util.Scanner;

public class CountUnique {
    String str;
    int n;

    public void countUniqueCharacters() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Masukkan kata:");
        str = scanner.nextLine();
        String trimmedStr = str.replaceAll("\\s+", "");

        for (int a = 0; a < trimmedStr.length(); a++) {
            char chr = trimmedStr.charAt(a);
            boolean printChar = false;

            for (int b = 0; b < a; b++) {
                if (trimmedStr.charAt(b) == chr) {
                    printChar = true;
                    break;
                }
            }

            if (!printChar) {
                System.out.println(chr);
                this.n++;
            }
        }

        System.out.println("Jumlah karakter unik: " + this.n);
    }
}