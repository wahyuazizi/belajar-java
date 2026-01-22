import java.util.Scanner;

public class StarsPyramid {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int angka = input.nextInt();
        String simbol = "*";
        boolean piramid = true;
        int i = 1;


        while(i>0){
            System.out.println(simbol.repeat(i));

            if(piramid){
                i++;
                if(i == angka ){
                    piramid = false;
                }
            } else{
                i--;
            }


        }


        input.close();
    }
}
