package service;
import model.BorrowRecord;
import util.FileManager;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class BorrowService {
    private ArrayList<BorrowRecord> records = new ArrayList<>();
    private String filePath;

    public BorrowService(String filePath) {
        this.filePath = filePath;
        loadRecords();
    }

    public void borrowBook(String bookId, String memberId) {
        records.add(new BorrowRecord(bookId, memberId));
    }

    public void returnBook(String bookId) {
        for (BorrowRecord r : records) {
            if (r.getBookId().equals(bookId) && !r.isReturned()) {
                r.setReturnDate(LocalDate.now());
                break;
            }
        }
    }

    public ArrayList<BorrowRecord> getAllRecords() { return records; }

    private void loadRecords() {
        List<String> lines = FileManager.readFromFile(filePath);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 3) {
                BorrowRecord r = new BorrowRecord(parts[0], parts[1]);
                r.setReturnDate("null".equals(parts[2]) ? null : LocalDate.parse(parts[2]));
                records.add(r);
            }
        }
    }

    public void saveRecords() {
        List<String> lines = new ArrayList<>();
        for (BorrowRecord r : records) {
            lines.add(r.getBookId() + "," + r.getMemberId() + "," + 
                (r.getReturnDate() == null ? "null" : r.getReturnDate().toString()));
        }
        FileManager.writeToFile(filePath, lines);
    }
}
