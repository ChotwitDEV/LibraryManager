package main;
import model.*;
import service.*;
import java.util.Scanner;
import gui.MainFrame;

public class Main {
    public static void main(String[] args) {
        BookService bookService = new BookService("/*Your FilePath*/");
        MemberService memberService = new MemberService("/*Your FilePath*/");
        BorrowService borrowService = new BorrowService("/*Your FilePath*/");
        Scanner sc = new Scanner(System.in);
        javax.swing.SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });

        int choice;
        do {
            System.out.println("\n=== Book borrowing and return system ===");
            System.out.println("1. List of all book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Add a new book to library");
            System.out.println("5. Add a new member");
            System.out.println("6. List of all member");
            System.out.println("7. Remove a book from library");
            System.out.println("8. Remove a member from library");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.println("\n List all book:");
                    bookService.getAllBooks().forEach(System.out::println);
                }
                case 2 -> {
                    System.out.print("Enter BookId: ");
                    String bookId = sc.nextLine();
                    System.out.print("Enter MemberId: ");
                    String memberId = sc.nextLine();
                    Book book = bookService.findBookById(bookId);
                    if (book != null && !book.isBorrowed()) {
                        book.setBorrowed(true);
                        borrowService.borrowBook(bookId, memberId);
                        System.out.println("Borrow SUCCESS!!");
                    } else System.out.println("Can't Borrow (Id invalid or Book was Borrowed)");
                }
                case 3 -> {
                    System.out.print("Enter BookId for return: ");
                    String bookId = sc.nextLine();
                    Book book = bookService.findBookById(bookId);
                    if (book != null && book.isBorrowed()) {
                        book.setBorrowed(false);
                        borrowService.returnBook(bookId);
                        System.out.println("Return SUCCESS!!");
                    } else System.out.println("No information or Book wasn't Borrowed");
                }
                case 4 -> { // เพิ่มหนังสือ
                    System.out.print("Enter BookId (EX B003): ");
                    String id = sc.nextLine();
                    System.out.print("Enter BookName: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    bookService.addBook(new Book(id, title, author));
                    bookService.saveBooks();
                    System.out.println("Added Book SUCCESS!!");
                }
                case 5 -> { // เพิ่มสมาชิก
                    System.out.print("Enter MemberId (EX M003): ");
                    String id = sc.nextLine();
                    System.out.print("Enter MemberName: ");
                    String name = sc.nextLine();
                    memberService.addMember(new Member(id, name));
                    memberService.saveMembers();
                    System.out.println("Added Member SUCCESS!!");
                }
                case 6 -> {//Members List
                    System.out.println("List All Members: ");
                    memberService.getAllMembers().forEach(System.out::println);
                }
                case 7 -> {//RemoveBook
                    System.out.print("Enter BookId (EX B003): ");
                    String id = sc.nextLine();
                    if (bookService.removeBookById(id)) {
                        System.out.println("Remove Book SUCCESS!!");    
                    } else {System.out.println("Book not found");}
                }
                case 8 -> {
                    System.out.print("Enter MemberId (EX M001): ");
                    String id = sc.nextLine();
                    if (memberService.removeMemberById(id)) {
                        System.out.println("Remove Member  SUCCESS!!");
                    } else {System.out.println("Member not found");}
                }
                case 0 -> {
                    // บันทึกข้อมูลก่อนออก
                    bookService.saveBooks();
                    memberService.saveMembers();
                    borrowService.saveRecords();
                    System.out.println("Data saved successfully ,Exit Program");
                }
                default -> System.out.println("Selected the wrong menu");
            }
        } while (choice != 0);
    }
}
