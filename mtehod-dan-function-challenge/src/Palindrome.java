import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String str = input.nextLine();

        boolean palindrome = true;

        int sisiKiri = 0;
        int sisiKanan = str.length()-1;

        for (int i = sisiKiri; i < sisiKanan; i++){
            if(str.charAt(i) != str.charAt(sisiKanan)){
                palindrome = false;
                break;
            }

            sisiKanan--;
        }

        System.out.println(palindrome);

        input.close();
    }
}