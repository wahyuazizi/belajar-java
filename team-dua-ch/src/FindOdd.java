

import java.util.Scanner;

public class FindOdd {
    public void run() {

        System.out.println("Masukan nama");
        Scanner scanner = new Scanner(System.in);

        String kalimat = scanner.nextLine();
        String[] namaInput = kalimat.split(" ");

        System.out.println("Nama dengan panjang ganjil:");
        boolean inisialisasi = true;
        for (String nama : namaInput) {
            if (nama.length() % 2 != 0) {
                if (!inisialisasi) {
                    System.out.print(", ");
                }
                System.out.print(nama);
                inisialisasi = false;
            }
        }
        System.out.println();
    }
}



