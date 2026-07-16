<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Link Bank Account</title>
</head>
<style>

        body {
            background: linear-gradient(to right, #74ebd5, #acb6e5);
            font-family: 'Segoe UI', sans-serif;
            margin: 0;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .form-card {
            background: #ffffff;
            padding: 40px;
            border-radius: 20px;
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
            width: 420px;
            animation: fadeIn 0.6s ease-in-out;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(-20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .form-card h2 {
            text-align: center;
            color: #2c3e50;
            margin-bottom: 30px;
        }

        .form-group {
            margin-bottom: 20px;
        }

        .form-group input {
            width: 100%;
            padding: 12px 15px;
            border: 1px solid #ccc;
            border-radius: 10px;
            font-size: 14px;
            transition: all 0.3s ease;
        }

        .form-group input:focus {
            border-color: #2980b9;
            outline: none;
            box-shadow: 0 0 6px #cce5ff;
        }

        input[type="submit"] {
            width: 100%;
            padding: 14px;
            background-color: #2980b9;
            color: white;
            font-size: 16px;
            border: none;
            border-radius: 10px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        input[type="submit"]:hover {
            background-color: #216b9a;
        }
    </style>
<body>
<h2>Link a New Bank Account</h2>
<form method="post" action="register">
    <input type="text" name="account_number" placeholder="Account Number" required><br><br>
    <input type="text" name="bank_name" placeholder="Bank Name" required><br><br>
    <input type="number" name="balance" placeholder="Balance" required><br><br>
    <input type="text" name="account_type" placeholder="Account Type" required><br><br>
    <input type="text" name="ifsc_code" placeholder="IFSC Code" required><br><br>
    <input type="text" name="mobile_number" placeholder="Mobile Number" required><br><br>
    <input type="date" name="opening_date" required><br><br>
    <input type="submit" value="Create Account">
</form>

</body>
</html>