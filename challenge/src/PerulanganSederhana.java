import java.util.Scanner;

public class PerulanganSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka = input.nextInt();
        for (int i = angka; i > 0; i--) {
            System.out.println(i + " - \"I will become a java developer\"");
        }
    }
}
