package entity;

public abstract class Book {
    protected Integer tempID;
    protected String title;
    protected int publicationYear;
    protected String bookCode;

    public Book(Integer tempID, String title, int publicationYear, String bookCode) {
        this.tempID = tempID;
        this.title = title;
        this.publicationYear = publicationYear;
        this.bookCode = bookCode;
    }

    public Book(String title, int publicationYear, String bookCode) {
        this.title = title;
        this.publicationYear = publicationYear;
        this.bookCode = bookCode;
    }

    public Book(String title, int publicationYear) {
        this.tempID = tempID;
        this.title = title;
        this.publicationYear = publicationYear;
    }

    public void setTempID(Integer tempID) {
        this.tempID = tempID;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getBookCode() {
        return bookCode;
    }

    public void setBookCode(String bookCode) {
        this.bookCode = bookCode;
    }

    public abstract String getTitle();

    public void setId(int id) {
        this.tempID = id;
    }

    public Integer getTempID() {
        return tempID;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + tempID +
                ", title='" + title + '\'' +
                ", publicationYear=" + publicationYear +
                ", bookCode='" + bookCode + '\'' +
                '}';
    }
}
