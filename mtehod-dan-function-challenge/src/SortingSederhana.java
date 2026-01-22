public class SortingSederhana {
    static int[] arr ={7,20,39,2,48,520,5,5};
    static int temp;
    static int min;

    static void selectionSort(int[] arr){
        for(int i = 0; i < arr.length; i++){
            min = i;

            for(int j = i+1; j < arr.length; j++){

                if(arr[min] > arr[j]){
                    min = j;
                }
            }
            temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }

    public static void main(String[] args) {
        selectionSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
