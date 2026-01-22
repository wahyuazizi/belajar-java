

import java.util.Arrays;
import java.util.Scanner;

public class RotateArray {
    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Program Rotasi Angka Array");
        System.out.print("Input jumlah array nya ");
        int jumlahArray = scanner.nextInt();


        int[] isiArray = new int[jumlahArray];

        System.out.println("Masukkan elemen array ");
        for (int i = 0; i < jumlahArray; i++) {
            isiArray[i] = scanner.nextInt();
        }

        System.out.print("Masukkan jumlah rotasi ");
        int rotasi = scanner.nextInt();

        rotasi = rotasi % jumlahArray;
        int[] hasil = new int[jumlahArray];

        for (int i = 0; i < rotasi; i++) {
            hasil[i] = isiArray[jumlahArray - rotasi + i];

        }
        for (int i = rotasi; i < jumlahArray; i++) {
            hasil[i] = isiArray[i - rotasi];
        }


        System.out.println("Array diputar sebanyak " +rotasi+ " kali " + Arrays.toString(hasil));
    }
}
