import java.util.Scanner;

public class MonsterDanSuperHero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nama =  input.nextLine();
        String peran = input.nextLine();

        if (nama.isBlank() && peran.isBlank()) {
            System.out.println("Nama dan Peran Harus Di Isi");
        } else if (!nama.isBlank() && peran.isBlank()) {
            System.out.println("Peran Harus Di Isi");
        } else if (!nama.isBlank() && peran.equals("Superhero")){
            System.out.printf("Selamat Datang %s %s, Kalahkan Semua Monster Di Muka Bumi", peran, nama);
        } else if (!nama.isBlank() && peran.equals("Monster")){
            System.out.printf("Selamat Datang %s %s, Hancurkan Semua Superhero Yang Ada", peran, nama);
        } else {
            System.out.printf("Selamat Datang %s, Pilih Peranmu Untuk Melanjutkan Game Ini", nama);
        }
    }
}
