import java.util.Scanner;

public class PairsNumbers {
    protected String arrNumberStr;
    protected Integer angka;
    int kolom =0;

    public PairsNumbers() {
    }

    public void run() {
        Scanner scan = new Scanner(System.in);

        System.out.print("Masukkan list angka, dipisah dengan spasi :");
        arrNumberStr = scan.nextLine();

        System.out.println("Masukkan angka : ");
        angka  = scan.nextInt();



        String[] splitStr = arrNumberStr.split(" ");
        int[] arrNumb = new int[splitStr.length];

        for (int i = 0; i < splitStr.length; i++) {
            arrNumb[i] = Integer.parseInt(splitStr[i]);
        }

        int[][] hasil = pasanganAngka(arrNumb, angka);

        for (int i = 0; i < hasil.length; i++) {
            System.out.println("[" + hasil[i][0] + ", " + hasil[i][1] + "]");
        }
    }


    public int[][] pasanganAngka(int[] arrNumb, int angka){


        int jmlPasangan = arrNumb.length;
        int[][] output = new int[jmlPasangan][2];


        for (int i = 0; i < arrNumb.length ; i++){

            for (int j=i+1; j< arrNumb.length ; j++){
                if(arrNumb[i] + arrNumb[j] == angka){
                    output[kolom][0] = arrNumb[i];
                    output[kolom][1] = arrNumb[j];
                    kolom++;
                }
            }
        }

        return output;

    }


}
