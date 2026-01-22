package entity;

//Novel memiliki kode novel sebagai id, judul, penerbit, tahun terbit dan penulis.

public class Novel extends Book {

    private String publisher;
    private String author;
    private char category='A';

    public Novel(Integer id, String title, int publicationYear, String bookCode, String publisher, String author, char category) {
        super(id, title, publicationYear, bookCode);
        this.publisher = publisher;
        this.author = author;
        this.category = category;
    }

    public Novel(String title, int publicationYear, String bookCode, String publisher, String author, char category) {
        super(title, publicationYear, bookCode);
        this.publisher = publisher;
        this.author = author;
        this.category = category;
    }

    public Novel(String title, int publicationYear, String publisher, String author, char category) {
        super(title, publicationYear);
        this.publisher = publisher;
        this.author = author;
        this.category = category;
    }

    @Override
    public String getTitle() {
        return title;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(char category) {
        this.category = category;
    }

    public char getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "Novel{" +
                "title='" + title + '\'' +
                ", publisher='" + publisher + '\'' +
                ", author='" + author + '\'' +
                ", category=" + category +
                ", publicationYear=" + publicationYear + '\'' +
                ", id=" + bookCode +
                '}';
    }
}
