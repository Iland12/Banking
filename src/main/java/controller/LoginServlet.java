package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.UsersDAO;

import java.io.IOException;

@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UsersDAO dao = new UsersDAO();

//        boolean result = dao.login(email, password);
        
        
        
        // Get user ID after successful login
        int userID = dao.login(email, password);

        if (userID > 0) {
//        	if (result) {

            HttpSession session = request.getSession();

            // Store user ID and email in session
            session.setAttribute("user_id", userID);
            session.setAttribute("usersEmail", email);

            response.sendRedirect("Dashboard");

        } else {

            request.setAttribute("error", "Invalid Email or Password.");

            RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
            rd.forward(request, response);
        }
    }
}