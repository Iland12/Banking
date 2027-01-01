<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import="java.util.ArrayList" %>
<%@ page import="model.AccountApplication" %>

<%
ArrayList<AccountApplication> applications =
    (ArrayList<AccountApplication>) request.getAttribute("applications");
%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


<table border="1" cellpadding="10">

    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Phone</th>
        <th>Account Type</th>
        <th>Status</th>
        
        <th>Action</th>
    </tr>

    <% if (applications != null) {
        for (AccountApplication app : applications) {
    %>

    <tr>
        <td><%= app.getId() %></td>
        <td><%= app.getName() %></td>
        <td><%= app.getEmail() %></td>
        <td><%= app.getPhone() %></td>
        <td><%= app.getAccountType() %></td>
        <td><%= app.getStatus() %></td>
        <td>

    <% if ("PENDING".equals(app.getStatus())) { %>

        <form action="ApproveAccountServlet" method="post"
              style="display:inline;">

            <input type="hidden" name="id"
                   value="<%= app.getId() %>">

            <button type="submit">Approve</button>

        </form>

        <form action="RejectAccountServlet" method="post"
              style="display:inline;">

            <input type="hidden" name="id"
                   value="<%= app.getId() %>">

            <button type="submit">Reject</button>

        </form>

    <% } else { %>

        <%= app.getStatus() %>

    <% } %>

</td>
        
    </tr>

    <% }
    } %>

</table>



</body>
</html>