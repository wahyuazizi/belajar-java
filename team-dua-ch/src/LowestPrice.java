import java.util.Arrays;
import java.util.Scanner;

public class LowestPrice {
    Integer[] tokoA;
    Integer[] tokoB;
    Integer n;
    public void run(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Jumlah Barang :");
        n = scanner.nextInt();

        tokoA = new Integer[n];
        tokoB = new Integer[n];

        int barangA = 0;
        while(barangA < n){
            System.out.print("Harga barang Toko A ke-" + (barangA + 1) + " : ");
            tokoA[barangA] = scanner.nextInt();
            barangA++;
        }
        int barangB =0;
        while(barangB < n){
            System.out.print("Harga barang Toko B ke-" + (barangB + 1) + " : ");
            tokoB[barangB] = scanner.nextInt();
            barangB++;
        }
        findTheLowest();
    }

    public void findTheLowest(){
        int minA = tokoA[0];
        int minB = tokoB[0];

        for (int i = 1; i < n; i++) {
            if (tokoA[i] < minA) {
                minA = tokoA[i];
            }
            if (tokoB[i] < minB) {
                minB = tokoB[i];
            }
        }

        int[] minArr = new int[2];
        minArr[0] = minA;
        minArr[1] = minB;

        System.out.println("Harga terendah Toko A: " + minA);
        System.out.println("Harga terendah Toko B: " + minB);
        System.out.println("Pasangan harga terendah : " + Arrays.toString(minArr));
        System.out.println("Total harga terendah: " + (minA + minB));
    }
}
