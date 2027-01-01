package controller;

import java.io.IOException;
import java.math.BigDecimal;

import model.AccountDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/DepositServlet")
public class DepositServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Check user session
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user_id") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("user_id");

        // 2. Get deposit amount
        try {

            BigDecimal amount = new BigDecimal(
                    request.getParameter("amount")
            );

            // 3. Validate amount
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                session.setAttribute("depositMessage",
                        "Please enter a valid amount.");
                response.sendRedirect("Dashboard");
                return;
            }

            // 4. Call DAO
            AccountDAO dao = new AccountDAO();

            boolean success = dao.depositMoney(userId, amount);

            // 5. Set result message
            if (success) {
                session.setAttribute("depositMessage",
                        "Money deposited successfully!");
            } else {
                session.setAttribute("depositMessage",
                        "Deposit failed. Please try again.");
            }

        } catch (NumberFormatException | NullPointerException e) {

            session.setAttribute("depositMessage",
                    "Please enter a valid amount.");
        }

        // 6. Return to dashboard
        response.sendRedirect("Dashboard");
    }
}