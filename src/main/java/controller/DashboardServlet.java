package controller;

import java.io.IOException;
import java.util.ArrayList;

import model.Account;
import model.AccountApplication;
import model.AccountDAO;
import model.Transaction;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Dashboard")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Check user session
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user_id") == null) {

            response.sendRedirect("login.jsp");
            return;
        }

        // 2. Get user ID
        int userId = (Integer) session.getAttribute("user_id");

        // 3. Create DAO object
        AccountDAO dao = new AccountDAO();

        // 4. Get application details
        AccountApplication app = dao.getApplicationByUserId(userId);

        // 5. Get bank account details
        Account account = dao.getAccountByUserId(userId);
        
        ArrayList<Transaction> transactions =
                dao.getTransactionHistory(userId);

        // 6. Send data to JSP
        request.setAttribute("application", app);
        request.setAttribute("account", account);
        request.setAttribute("transactions", transactions);

        // 7. Forward to dashboard
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}