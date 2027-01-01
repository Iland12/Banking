<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h4>${error }</h4>
<form action="AdminLoginServlet" method="post">
<input type="text" name="email" placeholder="Enter your Email"> <br><br>
<input type="text" name="password" placeholder="Enter your Password"> <br><br>
<input type="submit" value="Login">


</form>
</body>
</html>