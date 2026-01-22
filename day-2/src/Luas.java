import java.util.Scanner;

public class Luas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p = sc.nextInt();
        int l = sc.nextInt();
        int t = sc.nextInt();

        int luas = 2 * ((p * l) + (p * t) + (l * t));
        int volume = p * l * t;

        System.out.println(luas);
        System.out.println(volume);

        sc.close();
    }
}
