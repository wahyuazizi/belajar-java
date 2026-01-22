import java.util.Scanner;

public class Loop {
    public static void main (String[] args) {
//        For Loop
//        int angka = 0;
//
//        for (int i = 1; i <= 10; i++) {
//            angka += i;
//        }
//        System.out.println(angka);

//        While Loop
//         while (kondisi) {
//              // kode yang diulang
//          }

//        Scanner sc = new Scanner(System.in);
//        int n =  0;
//        while (n != 9){
//            System.out.println("""
//                Menu:
//                1. Pulsa
//                2. Paket
//                3. Promo
//                4. Musik
//                9. Keluar
//                Pilih menu: """);
//
//            n = sc.nextInt();
//
//            switch (n){
//                case 1:
//                    System.out.println("Pulsa Darurat");
//                    break;
//                case 2:
//                    System.out.println("Paket Internet");
//                    break;
//                case 3:
//                    System.out.println("Promo Paket");
//                    break;
//                case 4:
//                    System.out.println("Dengar Musik Pilihan");
//                    break;
//                case 9:
//                    System.out.println("Terima Kasih!");
//                    break;
//                default:
//                    System.out.println("Menu Tidak Tersedia");
//            }
//        }
//
//        sc.close();

//        Do While Loop
//        do {
//            // code block to be executed
//        }
//        while (condition);

        Scanner sc = new Scanner(System.in);
        int n =  0;
        do {
            System.out.println("""
                Menu:
                1. Pulsa
                2. Paket
                3. Promo
                4. Musik
                9. Keluar
                Pilih menu: """);

            n = sc.nextInt();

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
                case 9:
                    System.out.println("Terima Kasih!");
                    break;
                default:
                    System.out.println("Menu Tidak Tersedia");
            }
        }
        while (n!=9);
        sc.close();

    }
}
