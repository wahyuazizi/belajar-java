import java.util.Scanner;

public class PenjumlahanGanjilGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka = input.nextInt();

        int sumGanjil = 0;
        int sumGenap = 0;

        // GANJIL di bawah angka
        for (int i = 1; i < angka; i++) {
            if (i % 2 != 0) {
                sumGanjil += i;
            }
        }

        // GENAP N PERTAMA
        for (int i = 1; i <= angka; i++) {
            int genap = i * 2;
            sumGenap += genap;
        }


        System.out.println(sumGanjil);
        System.out.println(sumGenap);

        input.close();
    }
}
