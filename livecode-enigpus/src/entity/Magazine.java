package entity;


//Majalah memiliki kode majalah sebagai id, judul, periode terbit (mingguan atau bulanan) dan tahun terbit.

public class Magazine extends Book {

    private String publicationPeriod;
    private char category='B';

    public Magazine(Integer id, String title, int publicationYear, String bookCode, String publicationPeriod,  char category) {
        super(id, title, publicationYear, bookCode);
        this.publicationPeriod = publicationPeriod;
        this.category = category;
    }

    public Magazine(String title, int publicationYear, String bookCode, String publicationPeriod,  char category) {
        super(title, publicationYear, bookCode);
        this.publicationPeriod = publicationPeriod;
        this.category = category;
    }

    public Magazine(String title, int publicationYear, String publicationPeriod,  char category) {
        super(title, publicationYear);
        this.publicationPeriod = publicationPeriod;
        this.category = category;
    }

    @Override
    public String getTitle() {
        return title;
    }

    public String getPublicationPeriod() {
        return publicationPeriod;
    }

    public void setPublicationPeriod(String publicationPeriod) {
        this.publicationPeriod = publicationPeriod;
    }

    public void setCategory(char category) {
        this.category = category;
    }

    public char getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "Magazine{" +
                "title='" + title + '\'' +
                ", category=" + category +
                ", publicationPeriod='" + publicationPeriod + '\'' +
                ", publicationYear=" + publicationYear + '\'' +
                ", id=" + bookCode +
                '}';
    }
}
