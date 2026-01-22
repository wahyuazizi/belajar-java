import java.util.Scanner;

public class MenghitungKata {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String inputKata = input.nextLine();

        int totalKata = hitungKata(inputKata);
        System.out.println(totalKata);

        input.close();
    }

    static int hitungKata(String kata){
        String[] arrKata = kata.split(" ");
        int jmlKata = arrKata.length;

        return jmlKata;
    }
}
