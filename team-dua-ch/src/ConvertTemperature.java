import java.util.Scanner;

public class ConvertTemperature {
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Masukkan input (contoh: 25, \"F\"):");
        String baris = scanner.nextLine();

        if (baris.trim().isEmpty()) {
            System.out.println("Input tidak boleh kosong!");
            return;
        }

        String[] data = baris.split(",");

        if (data.length != 2) {
            System.out.println("Format salah! Gunakan: suhu, tipe");
            return;
        }

        String suhuStr = data[0].trim();
        String tipeStr = data[1].trim().replace("\"", "");

//         Validasi parameter suhu harus berupa angka
        if (!isAngka(suhuStr)) {
            System.out.println("Suhu harus berupa angka!");
            return;
        }

        double celsius = Double.parseDouble(suhuStr);

//         Validasi parameter tipe harus string
        if (tipeStr.length() != 1) {
            System.out.println("Tipe konversi tidak valid!");
            return;
        }

        char tipe = Character.toUpperCase(tipeStr.charAt(0));

        if (tipe != 'F' && tipe != 'K' && tipe != 'R') {
            System.out.println("Tipe harus F, K, atau R!");
            return;
        }

        double hasil = convertTemperature(celsius, tipe);
        System.out.println("Hasil konversi: " + hasil);

        scanner.close();
    }

    public static boolean isAngka(String s) {
        if (s == null || s.isEmpty()) return false;

        int num = 0;

//         Boleh ada angka negatif
        if (s.charAt(0) == '-') {
            if (s.length() == 1) return false;
            num = 1;
        }

        boolean isDot = false;

        for (int i = num; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '.') {
                if (isDot) return false;
                isDot = true;
            } else if (!Character.isDigit(c)) {
                return false;
            }
        }

        return true;
    }

    public static double convertTemperature(double celsius, char tipe) {
        if (tipe == 'F') {
            return (celsius * 9 / 5) + 32;
        } else if (tipe == 'K') {
            return celsius + 273.15;
        } else {
            return celsius * 4 / 5;
        }
    }
}
