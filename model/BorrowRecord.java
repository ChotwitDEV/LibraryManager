// BorrowRecord.java
package model;
import java.time.LocalDate;

public class BorrowRecord {
    private String bookId;
    private String memberId;
    private LocalDate borrowDate;
    private LocalDate returnDate; // null ถ้ายังไม่คืน

    public BorrowRecord(String bookId, String memberId) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = LocalDate.now();
    }

    public String getBookId() { return bookId; }
    public String getMemberId() { return memberId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate date) { this.returnDate = date; }

    public boolean isReturned() { return returnDate != null; }
}
