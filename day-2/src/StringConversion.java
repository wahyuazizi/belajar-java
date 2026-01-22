public class StringConversion {
    public static void main(String[] args) {
        // String Convertion

        String umurBakugo = "17";
        String kecepatan = "23.25";

        // menggunakan parse method
        int usia = Integer.parseInt(umurBakugo);
        double kecepatan2 = Double.parseDouble(kecepatan);
        System.out.println("kecepatan : " + kecepatan2);
        System.out.println("usia : " + usia);


        // number ke string
        // 1. concatination
        int age = 17;
        String ageString = age + "";
        System.out.println(ageString + 10);

        /// 2. String.valueOf()
        String ageString2 = String.valueOf(age);
        System.out.println(ageString2 + 10);

        /// 3. Integer.toString()
        String ageString3 = Integer.toString(age);
        System.out.println(ageString3 + 10);

    }
}
