package gui;

import model.*;
import service.*;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private BookService bookService;
    private MemberService memberService;
    private BorrowService borrowService;
    private JTextArea outputArea;

    public MainFrame() {
        // โหลดข้อมูลจากไฟล์
        bookService = new BookService("/*Your FilePath*/");
        memberService = new MemberService("/*Your FilePath*/");
        borrowService = new BorrowService("/*Your FilePath*/");

        setTitle("Library Manager System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // ========== ปุ่มเมนู ==========
        JPanel buttonPanel = new JPanel(new GridLayout(3, 3, 10, 10));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Menu"));

        JButton btnListBooks = new JButton("1. List All Books");
        JButton btnBorrowBook = new JButton("2. Borrow Book");
        JButton btnReturnBook = new JButton("3. Return Book");
        JButton btnAddBook = new JButton("4. Add Book");
        JButton btnAddMember = new JButton("5. Add Member");
        JButton btnListMembers = new JButton("6. List All Members");
        JButton btnRemoveBook = new JButton("7. Remove Book");
        JButton btnRemoveMember = new JButton("8. Remove Member");
        JButton btnExit = new JButton("0. Exit");

        buttonPanel.add(btnListBooks);
        buttonPanel.add(btnBorrowBook);
        buttonPanel.add(btnReturnBook);
        buttonPanel.add(btnAddBook);
        buttonPanel.add(btnAddMember);
        buttonPanel.add(btnListMembers);
        buttonPanel.add(btnRemoveBook);
        buttonPanel.add(btnRemoveMember);
        buttonPanel.add(btnExit);

        // ========== พื้นที่แสดงผล ==========
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        mainPanel.add(buttonPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        // ========== Action ของปุ่ม ==========
        btnListBooks.addActionListener(e -> {
            outputArea.setText("📚 Book List:\n");
            bookService.getAllBooks().forEach(book -> outputArea.append(book + "\n"));
        });

        btnListMembers.addActionListener(e -> {
            outputArea.setText("👤 Member List:\n");
            memberService.getAllMembers().forEach(member -> outputArea.append(member + "\n"));
        });

        btnAddBook.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter Book ID:");
            String title = JOptionPane.showInputDialog("Enter Book Title:");
            String author = JOptionPane.showInputDialog("Enter Author:");
            if (id != null && title != null && author != null) {
                bookService.addBook(new Book(id, title, author));
                bookService.saveBooks();
                outputArea.setText("✅ Book added successfully!");
            }
        });

        btnAddMember.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter Member ID:");
            String name = JOptionPane.showInputDialog("Enter Member Name:");
            if (id != null && name != null) {
                memberService.addMember(new Member(id, name));
                memberService.saveMembers();
                outputArea.setText("✅ Member added successfully!");
            }
        });

        btnBorrowBook.addActionListener(e -> {
            String bookId = JOptionPane.showInputDialog("Enter Book ID to borrow:");
            String memberId = JOptionPane.showInputDialog("Enter Member ID:");
            Book book = bookService.findBookById(bookId);
            if (book != null && !book.isBorrowed()) {
                book.setBorrowed(true);
                borrowService.borrowBook(bookId, memberId);
                outputArea.setText("✅ Borrowed book successfully.");
            } else {
                outputArea.setText("❌ Book not found or already borrowed.");
            }
        });

        btnReturnBook.addActionListener(e -> {
            String bookId = JOptionPane.showInputDialog("Enter Book ID to return:");
            Book book = bookService.findBookById(bookId);
            if (book != null && book.isBorrowed()) {
                book.setBorrowed(false);
                borrowService.returnBook(bookId);
                outputArea.setText("✅ Returned book successfully.");
            } else {
                outputArea.setText("❌ Book not found or not borrowed.");
            }
        });

        btnRemoveBook.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter Book ID to remove:");
            if (bookService.removeBookById(id)) {
                bookService.saveBooks();
                outputArea.setText("✅ Book removed.");
            } else {
                outputArea.setText("❌ Book not found.");
            }
        });

        btnRemoveMember.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter Member ID to remove:");
            if (memberService.removeMemberById(id)) {
                memberService.saveMembers();
                outputArea.setText("✅ Member removed.");
            } else {
                outputArea.setText("❌ Member not found.");
            }
        });

        btnExit.addActionListener(e -> {
            bookService.saveBooks();
            memberService.saveMembers();
            borrowService.saveRecords();
            JOptionPane.showMessageDialog(this, "✅ Data saved. Exiting...");
            System.exit(0);
        });
    }
}
