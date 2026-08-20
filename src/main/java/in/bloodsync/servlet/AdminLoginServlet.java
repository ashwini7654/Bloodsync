package in.bloodsync.servlet;

import java.io.IOException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminLoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String emailId = req.getParameter("email");
        String password = req.getParameter("password");
        
        ServletConfig sc = super.getServletConfig();
        String email = sc.getInitParameter("emailId");
        String pwd = sc.getInitParameter("password");
        
        if (emailId != null && emailId.equalsIgnoreCase(email) && password != null && password.equals(pwd)) {
            resp.sendRedirect("html/admin/admin_dashboard.html");
        } else {
            resp.sendRedirect("html/response_handling.html?type=login&status=failed");
        }
    }
}
