import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

class TransactionHandlingExample {

    // Database details
    static String url = "jdbc:mysql://localhost:3306/bankdb";
    static String username = "root";
    static String password = "password";

    // Method for money transfer
    static void transferMoney(int fromAccount, int toAccount, double amount) {

        Connection con = null;

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            con = DriverManager.getConnection(url, username, password);

            // Disable auto-commit
            con.setAutoCommit(false);

            // Debit query
            String debitQuery =
                    "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";

            PreparedStatement debitStmt =
                    con.prepareStatement(debitQuery);

            debitStmt.setDouble(1, amount);
            debitStmt.setInt(2, fromAccount);

            int debitRows = debitStmt.executeUpdate();

            // Credit query
            String creditQuery =
                    "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

            PreparedStatement creditStmt =
                    con.prepareStatement(creditQuery);

            creditStmt.setDouble(1, amount);
            creditStmt.setInt(2, toAccount);

            int creditRows = creditStmt.executeUpdate();

            // Commit transaction if both succeed
            if (debitRows > 0 && creditRows > 0) {

                con.commit();

                System.out.println("Transaction Successful!");
            } else {

                // Rollback if failure
                con.rollback();

                System.out.println("Transaction Failed. Rolled Back.");
            }

            // Close resources
            debitStmt.close();
            creditStmt.close();
            con.close();

        } catch (Exception e) {

            try {

                // Rollback on exception
                if (con != null) {
                    con.rollback();
                }

            } catch (Exception ex) {
                System.out.println("Rollback Error: " + ex.getMessage());
            }

            System.out.println("Transaction Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        // Transfer money
        transferMoney(1, 2, 500);
    }
}
