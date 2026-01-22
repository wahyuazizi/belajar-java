import java.util.Scanner;

public class Conditional {
    public static void main(String[] args) {

//      1. IF STATEMENT

//        int umur = 18;
//        if (umur >= 18) {
//            System.out.println("Boleh bikin sim");
//        }else{
//            System.out.println("Tidak boleh bikin sim");
//        }

        // menerima nilai lalu menampilkan gradenya
        /// A >= 90
        /// B >= 80
        /// C >= 70
        /// D >= 60
        /// E < 60
//        Scanner scan = new Scanner(System.in);
//        System.out.println("Enter Nilai: ");
//        int nilai = scan.nextInt();
//        if (nilai >= 90){
//            System.out.println("Grade A");
//        }else if (nilai >= 80) {
//            System.out.println("Grade B");
//        } else if (nilai >= 70) {
//            System.out.println("Grade C");
//        } else if (nilai >= 60) {
//            System.out.println("Grade D");
//        } else {
//            System.out.println("Grade E");
//        }

//        scan.close();


//        2. NESTED IF

//        Scanner input = new Scanner(System.in);
//        System.out.println("Masukkan username: ");
//        String username = input.nextLine();
//
//        System.out.println("Masukkan password: ");
//        String password = input.nextLine();
//
//        String usernamefixed = "wahyuazizi";
//        String passwordfixed = "123";
//
//        if (!username.equals(usernamefixed)) {
//            System.out.println("Username salah");
//        } else if (username.equals(usernamefixed)) {
//            if (password.equals(passwordfixed)) {
//                System.out.println("Login Berhasil");
//            } else if  (!password.equals(passwordfixed)) {
//                System.out.println("Password salah!");
//            }
//        }
//        input.close();

//        3. SWITCH Statement
        int exit = 9;
        System.out.println("""
                Menu:
                1. Pulsa
                2. Paket
                3. Promo
                4. Musik
                9. Keluar
                Pilih menu: """);
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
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
        sc.close();

    }
}