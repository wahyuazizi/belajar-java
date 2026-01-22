import java.time.Month;
import java.util.Scanner;

public class SwitchSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int tanggal = input.nextInt();
        int bulan = input.nextInt();
        int tahun = input.nextInt();

        String namaBulan;

        switch (bulan) {
            case 1:  namaBulan = "Januari"; break;
            case 2:  namaBulan = "Februari"; break;
            case 3:  namaBulan = "Maret"; break;
            case 4:  namaBulan = "April"; break;
            case 5:  namaBulan = "Mei"; break;
            case 6:  namaBulan = "Juni"; break;
            case 7:  namaBulan = "Juli"; break;
            case 8:  namaBulan = "Agustus"; break;
            case 9:  namaBulan = "September"; break;
            case 10: namaBulan = "Oktober"; break;
            case 11: namaBulan = "November"; break;
            case 12: namaBulan = "Desember"; break;
            default:
                System.out.println("Masukkan input yang sesuai");
                input.close();
                return;
        }

        System.out.printf("%d %s %d", tanggal, namaBulan, tahun);
        input.close();
    }
}
