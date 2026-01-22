public class Gedung {
    public static void main(String[] args) {

    }

    static int papanPengumuman = 300; //semua bisa liat static

    public static void methodA() { //lantai 3
        int papanTulis = 10; //bisa dipakai diseluruh lantai 3/ atau methodA


        if (true) { // ruang 301
            int postIt = 20; // cuma bisa dipake di if ini
            System.out.println(postIt);  //bisa diakses, masih di dalm 301
            System.out.println(papanTulis); // OK, masih di lantai 3
            System.out.println(papanPengumuman); // OK, masih di gedung yang sama
        }

        System.out.println(papanTulis); // sama2 di lantai 3
//        System.out.println(postIt); // ini eror karna local variable cuma bisa diakses di scopenya yaitu rang 301
    }

    public static void methodB(){ //lantai 2
//        System.out.println(papanTulis); //tidak bisa karna beda lantai/beda method
        System.out.println(papanPengumuman); //bisa diakses karna gedung yang sama/ scopenya sama yaitu class variable


        /*
         * lifecycle local variable:
         * method dipanggil -> variable lahir
         * method selesai -> variable mati
         *
         * lifecycle static variable:
         * program jalan -> static variable lahir
         * program berakhir -> static variable mati
         */
    }

}
