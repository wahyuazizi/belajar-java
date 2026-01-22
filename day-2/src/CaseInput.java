import java.util.Scanner;

public class CaseInput {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Masukkan umur: ");
        int umur = sc.nextInt();


        sc.nextLine();
        System.out.println("Masukkan nama lengkap: ");
        String namaLengkap = sc.nextLine();

        // output
        System.out.println("umur: " + umur);
        System.out.println("Nama lengkap: " + namaLengkap);


        sc.close();
    }
}
