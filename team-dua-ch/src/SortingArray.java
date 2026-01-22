import java.util.Scanner;

public class SortingArray {

//     Method insertion sort
    public static int[] insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        return arr;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan angka (contoh: 1, 5, 8, 6, 4): ");
        String input = scanner.nextLine().trim();

//         Validasi jika inputan kosong
        if (input.isEmpty()) {
            System.out.println("Input tidak boleh kosong!");
            return;
        }

//         Validasi jika format (hanya angka dan koma)
        if (!input.matches("-?\\d+(\\s*,\\s*-?\\d+)*")) {
            System.out.println("Input tidak valid! Hanya boleh bilangan bulat dipisahkan dengan koma.");
            return;
        }

//         Pisahkan input
        String[] data = input.split(",");
        int[] arr = new int[data.length];

//         Konversi ke integer
        for (int i = 0; i < data.length; i++) {
            arr[i] = Integer.parseInt(data[i].trim());
        }

//         Sorting
        insertionSort(arr);

//         Output
        System.out.print("Hasil sorting: [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
