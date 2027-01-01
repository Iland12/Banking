<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="model.AccountApplication"%>
<%@ page import="model.Account"%>

<%@ page import="model.Transaction" %>
<%@ page import="java.util.ArrayList" %>
<%
// Check user session
if (session == null || session.getAttribute("user_id") == null) {
	response.sendRedirect("login.jsp");
	return;
}

String email = (String) session.getAttribute("usersEmail");

AccountApplication app = (AccountApplication) request.getAttribute("application");

Account account = (Account) request.getAttribute("account");

// Get deposit message
String depositMessage = (String) session.getAttribute("depositMessage");

if (depositMessage != null) {
	session.removeAttribute("depositMessage");
}


// Transfer Message
String transferMessage =
    (String) session.getAttribute("transferMessage");

if (transferMessage != null) {
    session.removeAttribute("transferMessage");
}


// Transfer History

ArrayList<Transaction> transactions =
    (ArrayList<Transaction>) request.getAttribute("transactions");

%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Banking Dashboard</title>
</head>

<body>

	<h1>Welcome to Banking System</h1>

	<p>
		Logged in as:
		<%=email%></p>

	<hr>

	<%
	if (depositMessage != null) {
	%>

	<p>
		<strong><%=depositMessage%></strong>
	</p>

	<%
	}
	%>
	
	
	<% if (transferMessage != null) { %>

    <p>
        <strong><%= transferMessage %></strong>
    </p>

<% } %>

	<h2>Account Application</h2>

	<%
	if (app == null) {
	%>

	<h3>Apply for a Bank Account</h3>

	<form action="ApplyAccount" method="post">

		<label>Choose Account Type:</label> <select name="account_type"
			required>
			<option value="">Select Account Type</option>
			<option value="Savings">Savings Account</option>
			<option value="Current">Current Account</option>
		</select> <br>
		<br>

		<button type="submit">Apply Now</button>

	</form>

	<%
	} else if ("PENDING".equals(app.getStatus())) {
	%>

	<h3>Application Pending</h3>

	<p>Your account application is waiting for admin approval.</p>

	<p>
		Account Type:
		<%=app.getAccountType()%></p>

	<%
	} else if ("REJECTED".equals(app.getStatus())) {
	%>

	<h3>Application Rejected</h3>

	<p>Your account application has been rejected.</p>


	<form action="ApplyAccount" method="post">

		<label>Choose Account Type:</label> <select name="account_type"
			required>
			<option value="">Select Account Type</option>
			<option value="Savings">Savings Account</option>
			<option value="Current">Current Account</option>
		</select> <br>
		<br>

		<button type="submit">Apply Now</button>

	</form>


	<%
	} else if ("APPROVED".equals(app.getStatus())) {
	%>

	<h3>Application Approved!</h3>

	<p>Your bank account application has been approved.</p>

	<%
	if (account != null) {
	%>

	<hr>

	<h2>My Bank Account Details</h2>

	<p>
		Account Number: <strong><%=account.getAccountNumber()%></strong>
	</p>

	<p>
		Account Type:
		<%=account.getAccountType()%>
	</p>

	<p>
		Available Balance: ₹<%=account.getBalance()%>
	</p>

	<p>
		Account Status:
		<%=account.getStatus()%>
	</p>

	<hr>

	<h2>Deposit Money</h2>

	<form action="DepositServlet" method="post">

		<label>Enter Amount:</label> <input type="number" name="amount"
			min="0.01" step="0.01" placeholder="Enter deposit amount" required>

		<br>
		<br>

		<button type="submit">Deposit Money</button>

	</form>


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
	

<!-- Transaction history   -->


<hr>

<h2>Transaction History</h2>

<% if (transactions != null && !transactions.isEmpty()) { %>

    <table border="1" cellpadding="10" cellspacing="0">

        <thead>
            <tr>
                <th>ID</th>
                <th>Date</th>
                <th>Description</th>
                <th>Transaction Type</th>
                <th>Related Account</th>
                <th>Amount</th>
            </tr>
        </thead>

        <tbody>

            <% for (Transaction t : transactions) { %>

                <tr>

                    <td><%= t.getId() %></td>

                    <td><%= t.getTransactionDate() %></td>

                    <td><%= t.getDescription() %></td>

                    <td>
                        <% if ("CREDIT".equals(t.getTransactionType())) { %>

                            <strong style="color:green;">
                                CREDIT
                            </strong>

                        <% } else { %>

                            <strong style="color:red;">
                                DEBIT
                            </strong>

                        <% } %>
                    </td>

                    <td>
                        <%= t.getReceiverAccount() != null
                            ? t.getReceiverAccount()
                            : "-" %>
                    </td>

                    <td>
                        ₹<%= t.getAmount() %>
                    </td>

                </tr>

            <% } %>

        </tbody>

    </table>

<% } else { %>

    <p>No transactions found.</p>

<% } %>


	<%
	} else {
	%>

	<p>Your account details are not available yet. Please contact the
		administrator.</p>

	<%
	}
	%>

	<%
	}
	%>

	<hr>

	<a href="LogoutServlet">Logout</a>

</body>
</html>