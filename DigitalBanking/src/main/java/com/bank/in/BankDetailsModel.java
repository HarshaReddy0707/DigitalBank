package com.bank.in;



public class BankDetailsModel {

    private String account_number;
    private String bank_name;
    private String balance;
    private String account_type;
    private String ifsc_code;
    private String mobile_number;
    private java.sql.Date opening_date;
	

    public String getAccountNumber() {
        return account_number;
    }

    public void setAccountNumber(String account_number) {
        this.account_number = account_number;
    }

    public String getBankName() {
        return bank_name;
    }

    public void setBankName(String bank_name) {
        this.bank_name = bank_name;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }
    
    public String getAccountType() {
        return account_type;
    }

    
    public void setAccountType(String account_type) {
		// TODO Auto-generated method stub
    	this.account_type=account_type;
		
	}

    public String getIfscCode() {
        return ifsc_code;
    }

    public void setIfscCode(String ifsc_code) {
        this.ifsc_code = ifsc_code;
    }

    public String getMobileNumber() {
        return mobile_number;
    }

    public void setMobileNumber(String mobile_number) {
        this.mobile_number = mobile_number;
    }
    public java.sql.Date getOpeningDate() {
        return opening_date;
    }
    public void setOpeningDate(java.sql.Date opening_date) {
        this.opening_date = opening_date;
    }
    
    @Override
    public String toString() {
        return "BankDetailsModel [account_number=" + account_number + ", bank_name=" + bank_name
                + ", balance=" + balance + ", ifsc_code=" + ifsc_code + ", mobile_number=" + mobile_number
                + ", opening_date=" + opening_date + "]";
    }

}
