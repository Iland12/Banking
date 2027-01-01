package controller;

import java.io.IOException;

import model.Users;
import model.UsersDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/OTPServlet")
public class VerifyOTPServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("otp") == null) {

            response.sendRedirect("register.jsp");
            return;
        }

        String[] userOTP = request.getParameterValues("otp");
        if(userOTP== null || userOTP.length!= 6) {
            response.sendRedirect("otpVerification.jsp?error=Enter complete OTP");
            return;
        }

        String enteredOTP = String.join("", userOTP);
        
        String actualOTP = (String) session.getAttribute("otp");

        long expiry = (long) session.getAttribute("expiry");

        int attempts = (int) session.getAttribute("attempts");

        // Maximum 5 attempts
        if (attempts >= 5) {

            session.invalidate();

            response.sendRedirect("otpVerification.jsp?error=TooManyAttempts");
            return;
        }
        

        // Check OTP expiry
        if (System.currentTimeMillis() > expiry) {

            session.invalidate();

            response.sendRedirect("otpVerification.jsp?error=Expired");
            return;
        }

        // Check OTP
        if (enteredOTP != null && enteredOTP.equals(actualOTP)) {

            try {

                // Create POJO
                Users user = new Users();

                // Get session values and set into POJO
                user.setName((String) session.getAttribute("name"));
                user.setEmail((String) session.getAttribute("email"));
                user.setPhone((String) session.getAttribute("phone"));
                user.setPassword((String) session.getAttribute("password"));

                // Call DAO
                UsersDAO dao = new UsersDAO();

                boolean result = dao.register(user);

                if (result) {

                    session.invalidate();

                    response.sendRedirect("login.jsp");

                } else {

                    response.sendRedirect("otpVerification.jsp?error=failed");
                }

            } catch (Exception e) {

                e.printStackTrace();

                response.sendRedirect("otpVerification.jsp?error=failed");
            }

        } else {

            session.setAttribute("attempts", attempts + 1);

            response.sendRedirect("otpVerification.jsp?error=InvalidOTP");
        }
    }
}