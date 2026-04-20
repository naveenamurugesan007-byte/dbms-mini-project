package librarymanagement;

import java.sql.*;
import java.util.Scanner;

public class LibraryManagement1 {

    static final String DB_URL = "jdbc:mysql://localhost:3306/library_db?useSSL=false&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASS = "dbms";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {

            while (true) {
                System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
                System.out.println("1. View Books");
                System.out.println("2. View Members");
                System.out.println("3. View Issued Books");
                System.out.println("4. Add Book");
                System.out.println("5. Update Book");
                System.out.println("6. Delete Book");
                System.out.println("7. Add Member");
                System.out.println("8. Update Member");
                System.out.println("9. Delete Member");
                System.out.println("10. Add Issue");
                System.out.println("11. Update Issue");
                System.out.println("12. Delete Issue");
                System.out.println("13. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine(); // FIX

                switch (choice) {

                    case 1: viewBooks(conn); break;
                    case 2: viewMembers(conn); break;
                    case 3: viewIssues(conn); break;

                    case 4: addBook(conn, sc); break;
                    case 5: updateBook(conn, sc); break;
                    case 6: deleteBook(conn, sc); break;

                    case 7: addMember(conn, sc); break;
                    case 8: updateMember(conn, sc); break;
                    case 9: deleteMember(conn, sc); break;

                    case 10: addIssue(conn, sc); break;
                    case 11: updateIssue(conn, sc); break;
                    case 12: deleteIssue(conn, sc); break;

                    case 13:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= BOOKS =================
    static void viewBooks(Connection conn) throws SQLException {
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM books");
        System.out.println("\n--- Books ---");
        while (rs.next()) {
            System.out.println(rs.getString("book_id")+" | "+
                    rs.getString("title")+" | "+
                    rs.getString("author")+" | "+
                    rs.getInt("price"));
        }
    }

    static void addBook(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Book ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        System.out.print("Enter Price: ");
        int price = sc.nextInt();
        sc.nextLine();

        PreparedStatement ps = conn.prepareStatement("INSERT INTO books VALUES (?, ?, ?, ?)");
        ps.setString(1, id);
        ps.setString(2, title);
        ps.setString(3, author);
        ps.setInt(4, price);

        ps.executeUpdate();
        System.out.println("Book Added!");
    }

    static void updateBook(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Book ID: ");
        String id = sc.nextLine();

        System.out.print("Enter New Title: ");
        String title = sc.nextLine();

        System.out.print("Enter New Author: ");
        String author = sc.nextLine();

        System.out.print("Enter New Price: ");
        int price = sc.nextInt();
        sc.nextLine();

        PreparedStatement ps = conn.prepareStatement(
                "UPDATE books SET title=?, author=?, price=? WHERE book_id=?");

        ps.setString(1, title);
        ps.setString(2, author);
        ps.setInt(3, price);
        ps.setString(4, id);

        System.out.println(ps.executeUpdate()+" row(s) updated.");
    }

    static void deleteBook(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Book ID: ");
        String id = sc.nextLine();

        PreparedStatement ps = conn.prepareStatement("DELETE FROM books WHERE book_id=?");
        ps.setString(1, id);

        System.out.println(ps.executeUpdate()+" row(s) deleted.");
    }

    // ================= MEMBERS =================
    static void viewMembers(Connection conn) throws SQLException {
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM members");
        System.out.println("\n--- Members ---");
        while (rs.next()) {
            System.out.println(rs.getString("member_id")+" | "+
                    rs.getString("member_name")+" | "+
                    rs.getString("contact"));
        }
    }

    static void addMember(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Member ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        PreparedStatement ps = conn.prepareStatement("INSERT INTO members VALUES (?, ?, ?)");
        ps.setString(1, id);
        ps.setString(2, name);
        ps.setString(3, contact);

        ps.executeUpdate();
        System.out.println("Member Added!");
    }

    static void updateMember(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Member ID: ");
        String id = sc.nextLine();

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Contact: ");
        String contact = sc.nextLine();

        PreparedStatement ps = conn.prepareStatement(
                "UPDATE members SET member_name=?, contact=? WHERE member_id=?");

        ps.setString(1, name);
        ps.setString(2, contact);
        ps.setString(3, id);

        System.out.println(ps.executeUpdate()+" row(s) updated.");
    }

    static void deleteMember(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Member ID: ");
        String id = sc.nextLine();

        PreparedStatement ps = conn.prepareStatement("DELETE FROM members WHERE member_id=?");
        ps.setString(1, id);

        System.out.println(ps.executeUpdate()+" row(s) deleted.");
    }

    // ================= ISSUES =================
    static void viewIssues(Connection conn) throws SQLException {
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM issues");
        System.out.println("\n--- Issues ---");
        while (rs.next()) {
            System.out.println(rs.getString("issue_id")+" | "+
                    rs.getString("book_id")+" | "+
                    rs.getString("member_id")+" | "+
                    rs.getString("issue_date"));
        }
    }

    static void addIssue(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Issue ID: ");
        String issueId = sc.nextLine();

        System.out.print("Enter Book ID: ");
        String bookId = sc.nextLine();

        System.out.print("Enter Member ID: ");
        String memberId = sc.nextLine();

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        PreparedStatement ps = conn.prepareStatement("INSERT INTO issues VALUES (?, ?, ?, ?)");
        ps.setString(1, issueId);
        ps.setString(2, bookId);
        ps.setString(3, memberId);
        ps.setString(4, date);

        ps.executeUpdate();
        System.out.println("Issue Added!");
    }

    static void updateIssue(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Issue ID: ");
        String issueId = sc.nextLine();

        System.out.print("Enter New Book ID: ");
        String bookId = sc.nextLine();

        System.out.print("Enter New Member ID: ");
        String memberId = sc.nextLine();

        System.out.print("Enter New Date: ");
        String date = sc.nextLine();

        PreparedStatement ps = conn.prepareStatement(
                "UPDATE issues SET book_id=?, member_id=?, issue_date=? WHERE issue_id=?");

        ps.setString(1, bookId);
        ps.setString(2, memberId);
        ps.setString(3, date);
        ps.setString(4, issueId);

        System.out.println(ps.executeUpdate()+" row(s) updated.");
    }

    static void deleteIssue(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Issue ID: ");
        String id = sc.nextLine();

        PreparedStatement ps = conn.prepareStatement("DELETE FROM issues WHERE issue_id=?");
        ps.setString(1, id);

        System.out.println(ps.executeUpdate()+" row(s) deleted.");
    }
}