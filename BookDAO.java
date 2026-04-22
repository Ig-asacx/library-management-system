
import java.sql.*;

public class BookDAO {

    private Connection conn;

    public BookDAO() {
        this.conn = DBConnection.getConnection();
    }

    // ✅ Add a book to database
    public void addBook(Book book) {
        String sql = "INSERT INTO books (id, title, author, is_available) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, book.id);
            ps.setString(2, book.title);
            ps.setString(3, book.author);
            ps.setBoolean(4, book.isAvailable);
            ps.executeUpdate();
            System.out.println("Book added to database: " + book.title);
        } catch (SQLException e) {
            System.out.println("Error adding book: " + e.getMessage());
        }
    }

    // 📋 Display all books from database
    public void displayAllBooks() {
        String sql = "SELECT * FROM books";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- All Books ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id")
                        + " | Title: " + rs.getString("title")
                        + " | Author: " + rs.getString("author")
                        + " | Available: " + rs.getBoolean("is_available"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching books: " + e.getMessage());
        }
    }

    // 📤 Issue a book
    public void issueBook(int bookId, int memberId) {
        String updateSQL = "UPDATE books SET is_available = FALSE WHERE id = ? AND is_available = TRUE";
        String insertSQL = "INSERT INTO issued_books (book_id, member_id, issue_date) VALUES (?, ?, CURDATE())";
        try {
            PreparedStatement ps1 = conn.prepareStatement(updateSQL);
            ps1.setInt(1, bookId);
            int rows = ps1.executeUpdate();
            if (rows > 0) {
                PreparedStatement ps2 = conn.prepareStatement(insertSQL);
                ps2.setInt(1, bookId);
                ps2.setInt(2, memberId);
                ps2.executeUpdate();
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book not available or not found!");
            }
        } catch (SQLException e) {
            System.out.println("Error issuing book: " + e.getMessage());
        }
    }

    // 📥 Return a book
    public void returnBook(int bookId) {
        String updateSQL = "UPDATE books SET is_available = TRUE WHERE id = ?";
        String returnSQL = "UPDATE issued_books SET return_date = CURDATE() WHERE book_id = ? AND return_date IS NULL";
        try {
            PreparedStatement ps1 = conn.prepareStatement(updateSQL);
            ps1.setInt(1, bookId);
            ps1.executeUpdate();

            PreparedStatement ps2 = conn.prepareStatement(returnSQL);
            ps2.setInt(1, bookId);
            ps2.executeUpdate();

            System.out.println("Book returned successfully!");
        } catch (SQLException e) {
            System.out.println("Error returning book: " + e.getMessage());
        }
    }

    // 📋 Get all books as string for GUI
    public String getAllBooksAsString() {
        StringBuilder sb = new StringBuilder();
        String sql = "SELECT * FROM books";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                sb.append("ID: ").append(rs.getInt("id"))
                        .append(" | Title: ").append(rs.getString("title"))
                        .append(" | Author: ").append(rs.getString("author"))
                        .append(" | Available: ").append(rs.getBoolean("is_available"))
                        .append("\n");
            }
        } catch (SQLException e) {
            sb.append("Error: ").append(e.getMessage());
        }
        return sb.length() > 0 ? sb.toString() : "No books found!";
    }

    // ❌ Delete a book from database
    public void deleteBook(int bookId) {
        String sql = "DELETE FROM books WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Book deleted successfully!");
            } else {
                System.out.println("Book not found!");
            }
        } catch (SQLException e) {
            System.out.println("Error deleting book: " + e.getMessage());
        }
    }

}
