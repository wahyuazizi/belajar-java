import java.util.Scanner;

public class Continue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =  0;
        while (true){
            System.out.println("""
                Menu:
                1. Pulsa
                2. Paket
                3. Promo
                4. Musik
                9. Keluar
                Pilih menu: """);

            n = sc.nextInt();

            if(n < 1 || (n > 4 && n != 9)) {
                System.out.println("Menu Tidak Tersedia");
                continue;
            }

            if (n == 9){
                System.out.println("Terima Kasih!");
                break;
            }

            switch (n){
                case 1:
                    System.out.println("Pulsa Darurat");
                    break;
                case 2:
                    System.out.println("Paket Internet");
                    break;
                case 3:
                    System.out.println("Promo Paket");
                    break;
                case 4:
                    System.out.println("Dengar Musik Pilihan");
                    break;
            }
        }

        sc.close();
    }
}
