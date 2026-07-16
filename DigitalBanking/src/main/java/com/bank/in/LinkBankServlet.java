package com.bank.in;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/linkbank")
public class LinkBankServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private DigitalBankingDAO bankDao;

    public void init() {
        bankDao = new DigitalBankingDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accountNumber = request.getParameter("account_number");
        String mobileNumber = request.getParameter("mobile_number");

        DigitalBankingModel bank = new DigitalBankingModel();
        bank.setAccountNumber(accountNumber);
        bank.setMobileNumber(mobileNumber);

        String dbId = bankDao.linkBank(bank);

        if (dbId != null) {
            request.setAttribute("dbId", dbId);
            request.getRequestDispatcher("linksuccess.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "❌ Account not found or already linked.");
            request.getRequestDispatcher("link.jsp").forward(request, response);
        }
    }
}
