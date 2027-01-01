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

@WebServlet("/TransferServlet")
public class TransferServlet extends HttpServlet {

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

        try {

            // 2. Get form data
            String receiverAccount =
                    request.getParameter("receiver_account");

            String amountText =
                    request.getParameter("amount");

            if (receiverAccount == null || receiverAccount.isBlank()
                    || amountText == null || amountText.isBlank()) {

                throw new IllegalArgumentException();
            }

            BigDecimal amount = new BigDecimal(amountText.trim());

            // 3. Validate amount
            if (amount.compareTo(BigDecimal.ZERO) <= 0
                    || amount.stripTrailingZeros().scale() > 2) {

                session.setAttribute("transferMessage",
                        "Please enter a valid amount.");

                response.sendRedirect("Dashboard");
                return;
            }

            // 4. Call DAO
            AccountDAO dao = new AccountDAO();

            boolean success = dao.transferMoney(
                    userId, receiverAccount.trim(), amount
            );

            // 5. Set message
            if (success) {

                session.setAttribute("transferMessage",
                        "Money transferred successfully!");

            } else {

                session.setAttribute("transferMessage",
                        "Transfer failed. Check receiver account, balance and account status.");
            }

        }catch (IllegalArgumentException e)  {

            session.setAttribute("transferMessage",
                    "Please enter valid transfer details.");
        }

        // 6. Redirect to dashboard
        response.sendRedirect("Dashboard");
    }
}