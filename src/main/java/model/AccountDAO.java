package model;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AccountDAO {

	// 1. Check whether user already has an application
	public boolean hasApplication(int userId) {

		try {

			Connection con = DatabaseConnection.con();

			String sql = "SELECT id FROM account_applications WHERE user_id = ? AND status='APPROVED'";
			
			
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return true;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// 2. Submit account application
	public boolean applyForAccount(AccountApplication app) {

		
		try {
				String sql = """
						INSERT INTO account_applications (user_id, account_type, status) 
						VALUES (?, ?, 'PENDING')""";

			Connection con = DatabaseConnection.con(); 
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, app.getUserId());
			ps.setString(2, app.getAccountType());

			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// 3. Get application details
	public AccountApplication getApplicationByUserId(int userId) {

	

		try {
				Connection con = DatabaseConnection.con();
				String sql ="""
						SELECT * FROM account_applications WHERE user_id = ?
						 ORDER BY id DESC LIMIT 1
								""";
				PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, userId);

			   ResultSet rs = ps.executeQuery() ;

				if (rs.next()) {

					AccountApplication app = new AccountApplication();

					app.setId(rs.getInt("id"));
					app.setUserId(rs.getInt("user_id"));
					app.setAccountType(rs.getString("account_type"));
					app.setStatus(rs.getString("status"));
					app.setAppliedAt(rs.getTimestamp("applied_at"));

					return app;
				}
			

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}
	
	
	
	
	
	// ============ fetch all acount ==========
	
	public ArrayList<AccountApplication> getAllApplications() {

	    ArrayList<AccountApplication> list = new ArrayList<>();

	    try {

	        Connection con = DatabaseConnection.con();

	        String sql = """
	            SELECT a.*, u.user_name, u.user_email, u.user_phone
	            FROM account_applications a
	            JOIN users u ON a.user_id = u.user_id
	            ORDER BY a.id DESC
	        """;

	        PreparedStatement ps = con.prepareStatement(sql);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            AccountApplication app = new AccountApplication();

	            app.setId(rs.getInt("id"));
	            app.setUserId(rs.getInt("user_id"));
	            app.setName(rs.getString("user_name"));
	            app.setEmail(rs.getString("user_email"));
	            app.setPhone(rs.getString("user_phone"));
	            app.setAccountType(rs.getString("account_type"));
	            app.setStatus(rs.getString("status"));
	            app.setAppliedAt(rs.getTimestamp("applied_at"));

	            list.add(app);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	
	
	// approve account by admin
	public boolean approveApplication(int applicationId) {

	    Connection con = null;

	    try {

	        con = DatabaseConnection.con();
	        con.setAutoCommit(false);

	        // 1. Get application details
	        String sql = """
	            SELECT user_id, account_type, status
	            FROM account_applications
	            WHERE id = ?
	            FOR UPDATE
	        """;

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, applicationId);

	        ResultSet rs = ps.executeQuery();

	        if (!rs.next() || !"PENDING".equals(rs.getString("status"))) {
	            con.rollback();
	            return false;
	        }

	        int userId = rs.getInt("user_id");
	        String accountType = rs.getString("account_type");

	        // 2. Generate account number
	        String accountNumber = "2026" + System.currentTimeMillis();

	        // 3. Create bank account
	        String insert = """
	            INSERT INTO accounts
	            (user_id, account_number, account_type, balance)
	            VALUES (?, ?, ?, 0.00)
	        """;

	        PreparedStatement ps2 = con.prepareStatement(insert);

	        ps2.setInt(1, userId);
	        ps2.setString(2, accountNumber);
	        ps2.setString(3, accountType);

	        ps2.executeUpdate();

	        // 4. Update application status
	        String update = """
	            UPDATE account_applications
	            SET status = 'APPROVED'
	            WHERE id = ?
	        """;

	        PreparedStatement ps3 = con.prepareStatement(update);
	        ps3.setInt(1, applicationId);

	        ps3.executeUpdate();

	        con.commit();

	        return true;

	    } catch (Exception e) {

	        try {
	            if (con != null) con.rollback();
	        } catch (SQLException ex) {
	            ex.printStackTrace();
	        }

	        e.printStackTrace();

	    } finally {

	        try {
	            if (con != null) {
	                con.setAutoCommit(true);
	                con.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return false;
	}
	
	
	// account reject 
	
	public boolean rejectApplication(int applicationId) {

	    try {

	        Connection con = DatabaseConnection.con();

	        String sql = """
	            UPDATE account_applications
	            SET status = 'REJECTED'
	            WHERE id = ? AND status = 'PENDING'
	        """;

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, applicationId);

	        return ps.executeUpdate() > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	
	// get Account in User Dashboard
	
	public Account getAccountByUserId(int userId) {

	    Account account = null;

	    try {

	        Connection con = DatabaseConnection.con();

	        String sql = """
	                SELECT * FROM accounts
	                WHERE user_id = ?
	                """;

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, userId);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            account = new Account();

	            account.setId(rs.getInt("id"));
	            account.setUserId(rs.getInt("user_id"));
	            account.setAccountNumber(rs.getString("account_number"));
	            account.setAccountType(rs.getString("account_type"));
	            account.setBalance(rs.getBigDecimal("balance"));
	            account.setStatus(rs.getString("status"));
	            account.setCreatedAt(rs.getTimestamp("created_at"));

	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return account;
	}
	
	
	// =========== Deposit method ==============
public boolean depositMoney(int userId, BigDecimal amount) {

    Connection con = null;

    try {
        con = DatabaseConnection.con();
        con.setAutoCommit(false);

        // 1. Update account balance
        String updateSQL = """
            UPDATE accounts
            SET balance = balance + ?
            WHERE user_id = ?
            AND status = 'ACTIVE'
            """;

        PreparedStatement ps = con.prepareStatement(updateSQL);
        ps.setBigDecimal(1, amount);
        ps.setInt(2, userId);

        int updated = ps.executeUpdate();

        if (updated == 0) {
            con.rollback();
            return false;
        }

        // 2. Get account ID
        String accountSQL = """
            SELECT id FROM accounts
            WHERE user_id = ?
            """;

        PreparedStatement accountPS =
                con.prepareStatement(accountSQL);

        accountPS.setInt(1, userId);

        ResultSet rs = accountPS.executeQuery();

        if (!rs.next()) {
            con.rollback();
            return false;
        }

        int accountId = rs.getInt("id");

        // 3. Insert CREDIT transaction
        String transactionSQL = """
            INSERT INTO transactions
            (account_id, transaction_type, amount, description)
            VALUES (?, 'CREDIT', ?, 'Money Deposited')
            """;

        PreparedStatement transactionPS =
                con.prepareStatement(transactionSQL);

        transactionPS.setInt(1, accountId);
        transactionPS.setBigDecimal(2, amount);

        transactionPS.executeUpdate();

        // 4. Save both operations
        con.commit();

        return true;

    } catch (SQLException e) {

        try {
            if (con != null) {
                con.rollback();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        e.printStackTrace();
        return false;

    } finally {

        try {
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}




// ====================== Transfer Money ================
public boolean transferMoney(int senderUserId,
        String receiverAccount, BigDecimal amount) {

    Connection con = null;

    try {
        // Validate amount
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0
                || amount.stripTrailingZeros().scale() > 2) {
            return false;
        }

        con = DatabaseConnection.con();
        con.setAutoCommit(false);

        int senderId = -1;
        int receiverId = -1;

        String senderAccountNumber = null;
        BigDecimal senderBalance = null;

        boolean senderActive = false;
        boolean receiverActive = false;

        // 1. Lock both accounts
        String selectSQL = """
            SELECT id, user_id, account_number, balance, status
            FROM accounts
            WHERE user_id = ? OR account_number = ?
            ORDER BY id
            FOR UPDATE
            """;

        try (PreparedStatement ps = con.prepareStatement(selectSQL)) {

            ps.setInt(1, senderUserId);
            ps.setString(2, receiverAccount);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    int userId = rs.getInt("user_id");
                    int accountId = rs.getInt("id");

                    if (userId == senderUserId) {

                        senderId = accountId;
                        senderAccountNumber =
                                rs.getString("account_number");

                        senderBalance = rs.getBigDecimal("balance");

                        senderActive =
                                "ACTIVE".equals(rs.getString("status"));

                    } else {

                        receiverId = accountId;

                        receiverActive =
                                "ACTIVE".equals(rs.getString("status"));
                    }
                }
            }
        }

        // 2. Validate accounts
        if (senderId == -1 || receiverId == -1
                || senderId == receiverId
                || !senderActive || !receiverActive) {

            con.rollback();
            return false;
        }

        // 3. Check sender balance
        if (senderBalance.compareTo(amount) < 0) {
            con.rollback();
            return false;
        }

        // 4. Deduct money from sender
        String debitSQL = """
            UPDATE accounts
            SET balance = balance - ?
            WHERE id = ? AND balance >= ?
            AND status = 'ACTIVE'
            """;

        try (PreparedStatement ps = con.prepareStatement(debitSQL)) {

            ps.setBigDecimal(1, amount);
            ps.setInt(2, senderId);
            ps.setBigDecimal(3, amount);

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Sender debit failed");
            }
        }

        // 5. Add money to receiver
        String creditSQL = """
            UPDATE accounts
            SET balance = balance + ?
            WHERE id = ? AND status = 'ACTIVE'
            """;

        try (PreparedStatement ps = con.prepareStatement(creditSQL)) {

            ps.setBigDecimal(1, amount);
            ps.setInt(2, receiverId);

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Receiver credit failed");
            }
        }

        // 6. Insert sender DEBIT transaction
        String debitTransactionSQL = """
            INSERT INTO transactions
            (account_id, receiver_account, transaction_type,
             amount, description)
            VALUES (?, ?, 'DEBIT', ?, 'Money Transferred')
            """;

        try (PreparedStatement ps =
                con.prepareStatement(debitTransactionSQL)) {

            ps.setInt(1, senderId);
            ps.setString(2, receiverAccount);
            ps.setBigDecimal(3, amount);

            ps.executeUpdate();
        }

        // 7. Insert receiver CREDIT transaction
        String creditTransactionSQL = """
            INSERT INTO transactions
            (account_id, receiver_account, transaction_type,
             amount, description)
            VALUES (?, ?, 'CREDIT', ?, 'Money Received')
            """;

        try (PreparedStatement ps =
                con.prepareStatement(creditTransactionSQL)) {

            ps.setInt(1, receiverId);
            ps.setString(2, senderAccountNumber);
            ps.setBigDecimal(3, amount);

            ps.executeUpdate();
        }

        // 8. Commit everything
        con.commit();

        return true;

    } catch (SQLException e) {

        try {
            if (con != null) {
                con.rollback();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        e.printStackTrace();
        return false;

    } finally {

        try {
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

 // ================== Transfer History ===========


public ArrayList<Transaction> getTransactionHistory(int userId) {

    ArrayList<Transaction> transactions = new ArrayList<>();

    String sql = """
        SELECT t.*
        FROM transactions t
        JOIN accounts a ON t.account_id = a.id
        WHERE a.user_id = ?
        ORDER BY t.transaction_date DESC, t.id DESC
        """;

    try (
        Connection con = DatabaseConnection.con();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setInt(1, userId);

        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Transaction transaction = new Transaction();

                transaction.setId(rs.getInt("id"));
                transaction.setAccountId(rs.getInt("account_id"));
                transaction.setReceiverAccount(
                    rs.getString("receiver_account")
                );
                transaction.setTransactionType(
                    rs.getString("transaction_type")
                );
                transaction.setAmount(rs.getBigDecimal("amount"));
                transaction.setDescription(
                    rs.getString("description")
                );
                transaction.setTransactionDate(
                    rs.getTimestamp("transaction_date")
                );

                transactions.add(transaction);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return transactions;
}

	
}