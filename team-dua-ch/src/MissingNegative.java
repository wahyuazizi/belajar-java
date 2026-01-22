import java.util.Scanner;

public class MissingNegative {
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Masukkan angka (contoh: 1, 2, 3, -1, -2, -4)");
        String data = scanner.nextLine();

//         Validasi input kosong
        if (data.trim().isEmpty()) {
            System.out.println("Input tidak boleh kosong!");
            return;
        }

//         Validasi karakter
        if (!data.matches("[0-9,\\s-]+")) {
            System.out.println("Input tidak valid! Hanya boleh angka.");
            return;
        }

        String[] arr = data.split(",");

        boolean[] negative = new boolean[1000];
        boolean isNegative = false;

        for (String s : arr) {
            s = s.trim();

//             Validasi inputan tanda "-" saja
            if (s.equals("-")) {
                System.out.println("Input tidak valid!");
                return;
            }

            int angka = Integer.parseInt(s);

            if (angka < 0) {
                isNegative = true;
                negative[-angka] = true;
            }
        }

        if (!isNegative) {
            System.out.println("Tidak ada bilangan negatif.");
            return;
        }

//         Cari bilangan negatif terbesar yang hilang
        for (int i = 1; i < negative.length; i++) {
            if (!negative[i]) {
                System.out.println("Output: -" + i);
                return;
            }
        }
    }
}
