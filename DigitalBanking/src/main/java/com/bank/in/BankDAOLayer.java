package com.bank.in;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BankDAOLayer {

	public void linkBank(BankDetailsModel bank) throws SQLException {
		// TODO Auto-generated method stub
		try(Connection con = Databaseutil.getConnection()){
			PreparedStatement smt = con.prepareStatement("INSERT INTO bank_accounts(account_number, bank_name, balance, account_type, ifsc_code,opening_date, mobile_number)VALUES(?,?,?,?,?,?,?)");
			smt.setString(1,bank.getAccountNumber());
			smt.setString(2,bank.getBankName());
			smt.setInt(3,Integer.parseInt(bank.getBalance()));
			smt.setString(4,bank.getAccountType());
			smt.setString(5,bank.getIfscCode());
			smt.setDate(6, bank.getOpeningDate());
			smt.setString(7,bank.getMobileNumber());
			int res = smt.executeUpdate();
			System.out.println(res);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
