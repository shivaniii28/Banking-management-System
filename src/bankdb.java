import java.sql.*;
import java.util.Scanner;

public class bankdb {

    static final String url = "jdbc:mysql://localhost:3306/bankdb";
    static final String user = "root";
    static final String password = "WJ28@KRHPS";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            while (true) {

                System.out.println("\n===== BANKING SYSTEM =====");
                System.out.println("1. Create Account");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Check Balance");
                System.out.println("5. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                // CREATE ACCOUNT
                if (choice == 1) {

                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    String query = "INSERT INTO accounts(account_number, account_holder, balance) VALUES (?, ?, ?)";

                    PreparedStatement ps = con.prepareStatement(query);

                    ps.setInt(1, accNo);
                    ps.setString(2, name);
                    ps.setDouble(3, balance);

                    ps.executeUpdate();

                    System.out.println("Account Created Successfully!");

                }

                // DEPOSIT
                else if (choice == 2) {

                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double amount = sc.nextDouble();

                    String query = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

                    PreparedStatement ps = con.prepareStatement(query);

                    ps.setDouble(1, amount);
                    ps.setInt(2, accNo);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Amount Deposited Successfully!");
                    } else {
                        System.out.println("Account Not Found!");
                    }

                }

                // WITHDRAW
                else if (choice == 3) {

                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    System.out.print("Enter Withdraw Amount: ");
                    double amount = sc.nextDouble();

                    String query =
                            "UPDATE accounts SET balance = balance - ? WHERE account_number = ? AND balance >= ?";

                    PreparedStatement ps = con.prepareStatement(query);

                    ps.setDouble(1, amount);
                    ps.setInt(2, accNo);
                    ps.setDouble(3, amount);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Withdrawal Successful!");
                    } else {
                        System.out.println("Insufficient Balance or Account Not Found!");
                    }

                }

                // CHECK BALANCE
                else if (choice == 4) {

                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    String query = "SELECT * FROM accounts WHERE account_number = ?";

                    PreparedStatement ps = con.prepareStatement(query);

                    ps.setInt(1, accNo);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {

                        System.out.println("\nAccount Number : " + rs.getInt("account_number"));
                        System.out.println("Account Holder : " + rs.getString("account_holder"));
                        System.out.println("Balance        : " + rs.getDouble("balance"));

                    } else {
                        System.out.println("Account Not Found!");
                    }

                }

                // EXIT
                else if (choice == 5) {

                    System.out.println("Thank You!");
                    break;

                }

                else {
                    System.out.println("Invalid Choice!");
                }

            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}