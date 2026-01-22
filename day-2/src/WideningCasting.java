public class WideningCasting {
    public static void main(String[] args) {
        //Widening casting
        byte iniByte = 18;
        int iniInt = iniByte;
        long iniLong = iniInt;
        float iniFloat = iniLong;
        double iniDouble = iniFloat;
        System.out.println("Ini integer : " + iniInt);
        System.out.println("Ini double : " + iniDouble);

        char iniChar = 'Z';
        int ascii =  iniChar;
        System.out.println("Ini ASCII nya : " + ascii);
    }
}
