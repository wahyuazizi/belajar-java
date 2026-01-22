import java.util.Scanner;

public class CountVowels {

    public CountVowels() {
    }

    public void run() {
        Scanner input = new Scanner(System.in);
        System.out.print("masukkan string: ");
        String str = input.nextLine();

        String hasil = countVowels(str);
        System.out.println(hasil);
    }

    public static String countVowels(String str) {
        int a=0;
        int i=0;
        int u=0;
        int e=0;
        int o=0;

        str = str.toLowerCase();

        for (int indeks = 0; indeks < str.length(); indeks++) {
            char k = str.charAt(indeks);

            if (k == 'a'){
                a++;
            }else if(k == 'i'){
                i++;
            }else if (k == 'u'){
                u++;
            }else if (k == 'e'){
                e++;
            }else if (k == 'o'){
                o++;
            }

        }

        String hasil = String.format(
                "a = %d, i = %d, u = %d, e = %d, o = %d", a, i, u, e, o
        );
        return hasil;
    }


}
