import java.sql.*;

public class BankDAO {

    public static void createAccount(Account acc) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO accounts(name,balance) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, acc.getName());
            ps.setDouble(2, acc.getBalance());
            ps.executeUpdate();

            System.out.println("Account Created Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewAccounts() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM accounts");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("acc_no") + " | " +
                    rs.getString("name") + " | ₹" +
                    rs.getDouble("balance")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deposit(int accNo, double amount) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE accounts SET balance = balance + ? WHERE acc_no=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, accNo);
            ps.executeUpdate();

            System.out.println("Amount Deposited!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void withdraw(int accNo, double amount) {
        try {
            Connection con = DBConnection.getConnection();

            String check = "SELECT balance FROM accounts WHERE acc_no=?";
            PreparedStatement ps1 = con.prepareStatement(check);
            ps1.setInt(1, accNo);
            ResultSet rs = ps1.executeQuery();

            if (rs.next() && rs.getDouble("balance") >= amount) {
                String sql = "UPDATE accounts SET balance = balance - ? WHERE acc_no=?";
                PreparedStatement ps2 = con.prepareStatement(sql);
                ps2.setDouble(1, amount);
                ps2.setInt(2, accNo);
                ps2.executeUpdate();

                System.out.println("Withdrawal Successful!");
            } else {
                System.out.println("Insufficient Balance!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}