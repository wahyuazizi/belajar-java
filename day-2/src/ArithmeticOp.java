public class ArithmeticOp {
    public static void main(String[] args) {
        int a = 28;
        int b = 9;

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        int rata = (12 + 20 + 30) / 3;
        System.out.println("rata = " + rata);

        double rata2 = (12 + 20 + 31.3) / 3.5;
        System.out.println("rata2 = " + rata2);

        // template literal
        String nama = "Zi";
        int umur = 120;
        System.out.println("nama = " + nama + ", umur = " + umur);
        String teks = String.format("Halo %s, umur %d", nama, umur);
        System.out.println(teks);

        /// teks blok
        String json = """
                Haloooo,
                Selamat Sore.
                """;

        System.out.println(json);

    }
}
