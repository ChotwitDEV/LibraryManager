package service;
import model.Book;
import util.FileManager;
import java.util.ArrayList;
import java.util.List;

public class BookService {
    private ArrayList<Book> books = new ArrayList<>();
    private String filePath;

    public BookService(String filePath) {
        this.filePath = filePath;
        loadBooks();
    }

    public void addBook(Book b) { books.add(b); }
    public ArrayList<Book> getAllBooks() { return books; }
    
    public boolean removeBookById(String id) {return books.removeIf(book -> book.getId().equals(id)); }
    

    public Book findBookById(String id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);
    }

    private void loadBooks() {
        List<String> lines = FileManager.readFromFile(filePath);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 4) {
                Book b = new Book(parts[0], parts[1], parts[2]);
                b.setBorrowed(Boolean.parseBoolean(parts[3]));
                books.add(b);
            }
        }
    }

    public void saveBooks() {
        List<String> lines = new ArrayList<>();
        for (Book b : books) {
            lines.add(b.getId() + "," + b.getTitle() + "," + b.getAuthor() + "," + b.isBorrowed());
        }
        FileManager.writeToFile(filePath, lines);
    }
}
