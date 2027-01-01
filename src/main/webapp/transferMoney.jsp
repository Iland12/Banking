<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<hr>

	<h2>Transfer Money</h2>

	<form action="TransferServlet" method="post">

		<label>Receiver Account Number:</label> <input type="text"
			name="receiver_account" placeholder="Enter receiver account number"
			required> <br>
		<br> <label>Transfer Amount:</label> <input type="number"
			name="amount" min="0.01" step="0.01" placeholder="Enter amount"
			required> <br>
		<br>

		<button type="submit">Transfer Money</button>

	</form>
</body>
</html>