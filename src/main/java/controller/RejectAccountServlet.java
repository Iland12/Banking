package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import model.AccountDAO;

@WebServlet("/RejectAccountServlet")
public class RejectAccountServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        AccountDAO dao = new AccountDAO();

        boolean result = dao.rejectApplication(id);

        response.sendRedirect(
            "AdminDashboardServlet?msg=" + (result ? "rejected" : "failed")
        );
    }
}