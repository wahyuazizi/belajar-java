import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        EvaluateStudent std = new EvaluateStudent();
        LowestPrice lp = new LowestPrice();
        CountUnique cu = new CountUnique();
        FindOdd fo = new FindOdd();
        RotateArray ra = new RotateArray();
        MissingNegative mn = new MissingNegative();
        PairsNumbers pn = new PairsNumbers();
        CutBamboo cb = new CutBamboo();
        SortingArray sa = new SortingArray();
        ConvertTemperature ct = new ConvertTemperature();
        CountVowels cv = new CountVowels();


        int opsi;
        do{
            System.out.println("Welcome to the Team Challenge Program");
            System.out.println("1. Find the Largest Missing Negative Number");
            System.out.println("2. Pair of Numbers");
            System.out.println("3. Cut the Bamboo");
            System.out.println("4. Evaluate Student Scores");
            System.out.println("5. Lowest Price Pair");
            System.out.println("6. Sorting Array with Insertion Sort");
            System.out.println("7. Count Unique Characters");
            System.out.println("8. Rotate Array");
            System.out.println("9. Convert Temperature");
            System.out.println("10. Count Vowels");
            System.out.println("11. Find Odd-Length Names");
            System.out.println("12. Exit");
            System.out.println("Pilih menu: ");

            opsi = scanner.nextInt();
            switch (opsi){
                case 1:
                    mn.run();
                    break;
                case 2:
                    pn.run();
                    break;
                case 3:
                    cb.run();
                    break;
                case 4:
                    std.run();
                    break;
                case 5:
                    lp.run();
                    break;
                case 6:
                    sa.run();
                    break;
                case 7:
                    cu.countUniqueCharacters();
                    break;
                case 8:
                    ra.run();
                    break;
                case 9:
                    ct.run();
                    break;
                case 10:
                    cv.run();
                    break;
                case 11:
                    fo.run();
                    break;
                case 12:
                    System.out.println("Keluar Program");
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
                    break;
            }

        }while(opsi != 12);

        scanner.close();
    }
}