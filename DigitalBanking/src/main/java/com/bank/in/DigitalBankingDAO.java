package com.bank.in;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DigitalBankingDAO {

    public String generateDigitalBankingId() {
        int rand = (int) (Math.random() * 900000) + 100000;
        return "DB" + rand;
    }

    public String linkBank(DigitalBankingModel bank) {
        String dbId = generateDigitalBankingId();

        try (Connection con = Databaseutil.getConnection()) {
            PreparedStatement checkStmt = con.prepareStatement("SELECT 1 FROM bank_accounts WHERE account_number = ? AND mobile_number = ?");
            checkStmt.setString(1, bank.getAccountNumber());
            checkStmt.setString(2, bank.getMobileNumber());

            ResultSet rs = checkStmt.executeQuery();
            if (!rs.next()) {
                return null;
            }
            PreparedStatement alreadyLinkedStmt = con.prepareStatement("SELECT 1 FROM digital_banking WHERE account_number = ?");
                alreadyLinkedStmt.setString(1, bank.getAccountNumber());

                ResultSet rs2 = alreadyLinkedStmt.executeQuery();
                if (rs2.next()) {
                    return null;
                }
            PreparedStatement smt = con.prepareStatement("INSERT INTO digital_banking(db_id, account_number, mobile_number) VALUES (?, ?, ?)");
            smt.setString(1, dbId);
            smt.setString(2, bank.getAccountNumber());
            smt.setString(3, bank.getMobileNumber());

            int rows = smt.executeUpdate();
            return rows > 0 ? dbId : null;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
