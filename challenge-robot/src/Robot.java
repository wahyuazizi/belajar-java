public class Robot {
    protected int x;
    protected int y;
    protected Arah arah;

    public Robot(int x, int y, Arah arah) {
        this.x = x;
        this.y = y;
        this.arah = arah;
    }

    public void perintah(Perintah perintah){
        if(perintah == Perintah.A){
            maju();
        }else{
            belok(perintah.getDeltaArah());
        }
    }

    public void maju(){
        switch (arah) {
            case NORTH:
                y += 1;
                break;
            case SOUTH:
                y -= 1;
                break;
            case EAST:
                x += 1;
                break;
            case WEST:
                x -= 1;
                break;
        }
    }

    public void belok(int nilaiArah){
        this.arah = this.arah.belok(nilaiArah);
    }

    public void execute(String perintah){
        for(char c: perintah.toCharArray()){
            Perintah p = Perintah.valueOf(String.valueOf(c));
            perintah(p);

            System.out.println(
                    c + " --> {" + arah + ", " + x + ", " + y + "}"
            );

            System.out.println();
            System.out.println(
                    "Posisi akhir: " +
                            arah + ", " + x + ", " + y
            );
        }
    }
}

enum Perintah{
    A(0),
    L(-1),
    R(1);

    private final int deltaArah;

    Perintah(int arahPerintah) {
        this.deltaArah = arahPerintah;
    }

    public int getDeltaArah() {
        return deltaArah;
    }
}

enum Arah{
    NORTH,
    EAST,
    SOUTH,
    WEST;

    public Arah belok(int delta){
        Arah[] semuaArah = Arah.values();
        int totalArah = semuaArah.length;

        int indexNow = this.ordinal();
        int indexNew = (indexNow + delta)%totalArah;

        if(indexNew < 0){
            indexNew += totalArah;
        }

        return semuaArah[indexNew];
    }

}