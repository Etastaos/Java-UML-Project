import java.util.ArrayList;
import java.util.List;

public class Book {
    private String isbn;
    private String title;
    private List<Author> authors=new ArrayList<>();
    private boolean available = true;
 public String getIsbn() {
        
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
