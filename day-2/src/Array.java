import java.util.Arrays;
import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
//        ARRAY

////        deklarasi
//        int[] angka;
//
////        inisialisasi
//        angka = new int[5];
//
////        deklarasi dan inisialisasi
//        int[] angka2 = new int[5];
//        angka2[0] = 1;
//        angka2[1] = 2;
//        angka2[2] = 3;
//        angka2[3] = 4;
//        angka2[4] = 5;

////        Array Literal
//        int[] angka = {3,2,1,5,4};
//
//
//
////        Array Method
////        toString
//        System.out.println(Arrays.toString(angka));
//
////        sort
//        Arrays.sort(angka);
//        System.out.println(Arrays.toString(angka));

        /*String[] kotakBuah = {"Kelengkeng", "Apel", "Mangga", "Jeruk", "Alpukat"};

//        System.out.println(kotakBuah); // Menunjukkan representasi objek array pada memori
        System.out.println(Arrays.toString(kotakBuah));
        System.out.println(kotakBuah[0]);

        kotakBuah[0] = "Durian";

//        Looping pada array
        for (int i = 0; i < kotakBuah.length; i++) {
            System.out.println(kotakBuah[i]);
        }

        for(String buah : kotakBuah){
            System.out.println(buah);
        }

         */
/*
//        Input array dari user
        Scanner input = new Scanner(System.in);
        System.out.println("Berapa jumlah data? ");

        int n = input.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Masukkan nilai ke " + (i + 1) + " : ");
            numbers[i] = input.nextInt();
        }

        System.out.println("Data yang diinput");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println((i+1) + " : " + numbers[i]);
        }

        input.close();

 */
//        Pencarian Nilai
        int [] numbers = {10,35,24,47,58,87};

        int target = 47;
        int index = -1;

        for (int i = 0; i < numbers.length; i++){
            if (numbers[i] == target){
                index = i;
                break;
            }
        }

        if(index == -1){
            System.out.println(target + " not found");
        }else{
            System.out.println(target + " found at index " + index);
        }


    }
}
