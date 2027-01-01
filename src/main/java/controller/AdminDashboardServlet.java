package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import model.AccountDAO;

@WebServlet("/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        AccountDAO dao = new AccountDAO();

        request.setAttribute("applications",
                dao.getAllApplications());

        RequestDispatcher rd =
                request.getRequestDispatcher("admin_dashboard.jsp");

        rd.forward(request, response);
    }
}