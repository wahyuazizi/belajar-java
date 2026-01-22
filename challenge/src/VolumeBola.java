import java.util.Scanner;

public class VolumeBola {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
//        System.out.print("Masukkan Radius: ");
        double radius = input.nextDouble();
//        System.out.println(radius);

        final double PI = 3.14;
        double volumeBola = ((4d/3d) * PI )* Math.pow(radius, 3);

        System.out.println(volumeBola);

        input.close();

    }
}