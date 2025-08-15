import java.sql.*;

public class LibraryDB {
    Connection con;

    public LibraryDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/LibraryDB", "root", "2822UHDERDARSINi@3"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addBook(int id, String title, String author) {
        try {
            PreparedStatement ps = con.prepareStatement("INSERT INTO books (id, title, author, isIssued) VALUES (?, ?, ?, false)");
            ps.setInt(1, id);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.executeUpdate();
            System.out.println("Book added to database.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void displayBooks() {
        try {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM books");
            while (rs.next()) {
                Book b = new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getBoolean("isIssued")
                );
                b.displayInfo();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void issueBook(int id) {
        try {
            PreparedStatement ps = con.prepareStatement("UPDATE books SET isIssued = true WHERE id = ? AND isIssued = false");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Book issued.");
            else
                System.out.println("Book not available or already issued.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void returnBook(int id) {
        try {
            PreparedStatement ps = con.prepareStatement("UPDATE books SET isIssued = false WHERE id = ? AND isIssued = true");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Book returned.");
            else
                System.out.println("Book not found or was not issued.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}