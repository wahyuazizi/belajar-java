import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nomor = input.nextInt();
        String genap = (nomor % 2 == 0) ? "Genap" : "Ganjil";
        System.out.println(genap);
        input.close();

    }
}
