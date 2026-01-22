public class NarrowingCasting {
    public static void main(String[] args) {
        //Narrowing casting
        double pi = 3.14;
        int nilaiPi = (int) pi;
        System.out.println("nilai pi : " + nilaiPi);

        int bigNumber = 145;
        byte bigByte = (byte) bigNumber;
        System.out.println("bigByte : " + bigByte);
    }
}
