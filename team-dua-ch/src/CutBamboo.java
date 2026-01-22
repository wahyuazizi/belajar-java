import java.util.Scanner;

public class CutBamboo {

    int cuts = 0;
    String arrNumberStr;

    public CutBamboo() {
    }

    public void run() {
        Scanner scan = new Scanner(System.in);

        System.out.print("Masukkan list bamboo, pisah dengan spasi maks 3 list :");
        arrNumberStr = scan.nextLine();

        System.out.println("Masukkan cut berapa: ");
        cuts  = scan.nextInt();

        String[] splitStr = arrNumberStr.split(" ");
        int[] arrNumb = new int[3];

        for (int i = 0; i < splitStr.length; i++) {
            arrNumb[i] = Integer.parseInt(splitStr[i]);
        }

        cutBamboo(arrNumb,cuts);
    }

    public static void cutBamboo(int[] arrNumb, int cuts){
        printBamboo(arrNumb);

        for(int j=1;j<=cuts;j++) {
            for (int k = 0; k < arrNumb.length; k++) {
                if (arrNumb[k] >0) {
                    arrNumb[k]--;
                }
            }

            printBamboo(arrNumb);
        }
    }

    public static void printBamboo(int[] arrNumb){
        for (int i =0; i<arrNumb.length; i++){
            String panjangBambu = "-".repeat(arrNumb[i]);
            System.out.println("|" + panjangBambu);
        }
    }
}
