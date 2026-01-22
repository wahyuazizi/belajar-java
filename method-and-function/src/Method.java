public class Method {
    public static void main(String[] args) {
        sayHello();

        sayHello("zizi");

        System.out.println(getLuckyNumber());

        int total = sum(3, 5);
        System.out.println(total);

        double totalAvg = average(3,4,2,6);
        System.out.println(totalAvg);
    }

//    parameterless dan returnless
    static void sayHello(){
        System.out.println("Hello World");
    }

//    parameter dan returnless
    static void sayHello(String nama){
        System.out.println("Hello "+ nama);
    }

//    tanpa parameter dengan return
    static int getLuckyNumber(){
        return 7;
    }


//    dengan parameter dan dengan return
    static int sum(int a, int b){
        int hasil = a +b;
        return hasil;
    }

//    multiple parameter
    static double average(int a, int b, int c, int d){
        double avg = (a+b+c+d)/4.0;
        return avg;
    }

}