import java.util.Scanner;

public class TernaryOp {
    public static void main(String[] args){
//        TERNARY
//        sintaksnya
//        variable = (condition) ? expressionTrue :  expressionFalse;
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Masukkan Nilai: ");
//        int n = sc.nextInt();
//        String nilai = (n < 75) ? "Tidak Lulus" : "Lulus";
//        System.out.println(nilai);
//        sc.close();


//        NESTED TERNARY
        Scanner sc = new Scanner(System.in);
        System.out.println("Masukkan Nilai: ");
        int n = sc.nextInt();
        String nilai = (n >= 90) ? "Lulus"
                : (n >= 75) ? "Remidi"
                : "Tidak Lulus";
        System.out.println(nilai);
        sc.close();

    }


}
