package controller;

import java.io.IOException;

import model.AccountApplication;
import model.AccountDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ApplyAccount")
public class ApplyAccountServlet extends HttpServlet {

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

        // 2. Get user ID
        int userId = (Integer) session.getAttribute("user_id");

        // 3. Get account type
        String accountType = request.getParameter("account_type");

        // 4. Create DAO object
        AccountDAO dao = new AccountDAO();

        // 5. Check existing application
        if (dao.hasApplication(userId)) {

            response.sendRedirect("Dashboard?error=exists");
            return;
        }

        // 6. Create Model object
        AccountApplication app = new AccountApplication();

        app.setUserId(userId);
        app.setAccountType(accountType);

        // 7. Submit application
        boolean result = dao.applyForAccount(app);

        // 8. Redirect
        if (result) {

            response.sendRedirect("Dashboard?success=applied");

        } else {

            response.sendRedirect("Dashboard?error=failed");
        }
    }
}