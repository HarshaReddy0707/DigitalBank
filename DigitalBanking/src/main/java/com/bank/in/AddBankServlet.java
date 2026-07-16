package com.bank.in;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/register")
public class AddBankServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private BankDAOLayer bankDao;

	public void init() {
		bankDao = new BankDAOLayer();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) {
		try {
			request.getRequestDispatcher("Login.jsp").forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String account_number = request.getParameter("account_number");
		String bank_name = request.getParameter("bank_name");
		String balance = request.getParameter("balance");
		String account_type = request.getParameter("account_type");
		String ifsc_code = request.getParameter("ifsc_code");
		String mobile_number = request.getParameter("mobile_number");

		String opening_date_str = request.getParameter("opening_date");
		Date opening_date = Date.valueOf(opening_date_str);

		BankDetailsModel bank = new BankDetailsModel();
		bank.setAccountNumber(account_number);
		bank.setBankName(bank_name);
		bank.setBalance(balance);
		bank.setAccountType(account_type);
		bank.setIfscCode(ifsc_code);
		bank.setMobileNumber(mobile_number);
		bank.setOpeningDate(opening_date); 

		try {
			bankDao.linkBank(bank);
			request.getRequestDispatcher("Success.jsp").forward(request, response);
		} catch (SQLException e) {
			e.printStackTrace();
		}

		
	}
}
