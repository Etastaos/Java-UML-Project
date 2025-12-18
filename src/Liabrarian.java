  import java.util.ArrayList;
  import java.util.List;

public class Liabrarian {
    private String librarianId;
    private String name;
    private List<Book> books=new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }
}

