package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class AdminLoginServlet
 */
@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
	String email =request.getParameter("email");
	String password =request.getParameter("password");
	
	
	
	RequestDispatcher rd = request.getRequestDispatcher("admin_login.jsp");
		
			
	if (email == null ||password ==null) {
		
		request.setAttribute("error", "Please fill all input.");
		rd.forward(request, response);
		
		return;
	}
	
	if (email.equals("farid@gmail.com") && password.equals("1234")) {
		
		response.sendRedirect("AdminDashboardServlet");
		
		
	}
	
	else {
		
		request.setAttribute("error","Incorrect email or password");
		
		rd.forward(request, response);
		return;
		
	}
		
		
	}

}