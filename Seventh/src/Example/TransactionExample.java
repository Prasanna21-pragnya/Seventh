package Example;
import java.sql.*;

public class TransactionExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String user = "root";
        String password = "yourpassword";

        Connection conn = null;

        try {
            // 1. Connect to database
            conn = DriverManager.getConnection(url, user, password);
            
            // 2. Disable auto-commit
            conn.setAutoCommit(false);

            // 3. Execute SQL statements
            PreparedStatement stmt1 = conn.prepareStatement("INSERT INTO accounts VALUES (?, ?)");
            stmt1.setInt(1, 101);
            stmt1.setString(2, "John");
            stmt1.executeUpdate();

            PreparedStatement stmt2 = conn.prepareStatement("UPDATE accounts SET name=? WHERE id=?");
            stmt2.setString(1, "Johnny");
            stmt2.setInt(2, 101);
            stmt2.executeUpdate();

            // 4. Commit if successful
            conn.commit();
            System.out.println("Transaction committed successfully!");

        } catch (SQLException e) {
            try {
                // 5. Rollback if an error occurs
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Transaction rolled back due to error.");
                }
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}
