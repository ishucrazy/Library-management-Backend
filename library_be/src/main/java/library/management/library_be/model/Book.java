package library.management.library_be.model;
import jakarta.persistence.*;



@Entity
@Table(name = "books")

public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long bookId;
    private int quantity;
    private String title;
    private String author;
    private String category;

    public Book() {
    }

    public Book(int quantity, String title, String author, String category) {
        this.quantity = quantity;
        this.title = title;
        this.author = author;
        this.category = category;
    }

    public Long getBookId() {
        return bookId;
    }
     public int getQuantity() {
        return quantity;
    }
      public String getTitle() {
        return title;
    }
     public String getAuthor() {
        return author;
    }
     public String getCategory() {
            return category;
    }



    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setCategory(String category) {
        this.category = category;
    }
     public void setAuthor(String author) {
        this.author = author;
    }

}
