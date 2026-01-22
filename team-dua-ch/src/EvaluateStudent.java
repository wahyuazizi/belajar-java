import java.util.Scanner;

public class EvaluateStudent {
    String[] namaSiswa;
    Double[] nilaiMatematika;
    Double[] nilaiBahasaInggris;


    public void run(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Jumlah Siswa :");
        int n = scanner.nextInt();
        scanner.nextLine();

        namaSiswa = new String[n];
        nilaiMatematika = new Double[n];
        nilaiBahasaInggris = new Double[n];

        int i =0;
        while(i < n){
            System.out.print("Nama: ");
            namaSiswa[i] = scanner.nextLine();

            System.out.print("Nilai Math: ");
            nilaiMatematika[i] = scanner.nextDouble();

            System.out.print("Nilai English: ");
            nilaiBahasaInggris[i] = scanner.nextDouble();
            scanner.nextLine();

            i++;
        }

        averageScore();
    }

    public void averageScore(){
        for(int i =0; i < namaSiswa.length;i++){
            double avg = (nilaiMatematika[i] + nilaiBahasaInggris[i])/2;
            if(avg > 70.0){
                System.out.println(namaSiswa[i] + " memiliki rata-rata nilai : " + avg);
            }else{
                System.out.println(namaSiswa[i] + " harus mencoba lebih keras");
            }
        }

    }
}
