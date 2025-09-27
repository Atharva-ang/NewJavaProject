package model;

public class Book extends BaseEntity {
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
        touch();
    }

    public String getIsbn() {
        return isbn;
        //Don't set ISBN after setting it once
    }
    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
        touch();
    }

    //optional: no status here, BookCopy will track it
    public Book(String title, String author, String isbn, int publicationYear) {
        super();
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;


    }

    public void updateDetails(String title, String author, String isbn, int publicationYear) {
        setTitle(title);
        setAuthor(author);
        setPublicationYear(publicationYear);
    }
}
