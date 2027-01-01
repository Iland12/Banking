package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import model.AccountDAO;

@WebServlet("/ApproveAccountServlet")
public class ApproveAccountServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        AccountDAO dao = new AccountDAO();

        boolean result = dao.approveApplication(id);

        if (result) {
            response.sendRedirect("AdminDashboardServlet?msg=approved");
        } else {
            response.sendRedirect("AdminDashboardServlet?msg=failed");
        }
    }
}