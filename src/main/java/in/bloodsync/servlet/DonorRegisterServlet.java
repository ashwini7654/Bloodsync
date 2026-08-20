package in.bloodsync.servlet;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

import in.bloodsync.dao.BloodDonorDao;
import in.bloodsync.dbutil.EmailService;
import in.bloodsync.pojo.BloodDonorPojo;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DonorRegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String bloodType = req.getParameter("blood_type");
        String city = req.getParameter("city");
        String contactNumber = req.getParameter("contact");
        String email = req.getParameter("email");
        
        BloodDonorPojo donor = new BloodDonorPojo();
        donor.setName(name);
        donor.setBloodType(bloodType);
        donor.setCity(city);
        donor.setContact(contactNumber);
        donor.setEmail(email);
        
        try {
            boolean ans = BloodDonorDao.addDonor(donor);  
            if (ans) {
                EmailService.sendDonorRegistrationEmail(email, name, bloodType, city, contactNumber);
                resp.sendRedirect("html/response_handling.html?type=donor&status=success");
            } else {
                resp.sendRedirect("html/response_handling.html?type=donor&status=failed");
            }
        } catch (SQLException ex) {
            String encodedMsg = URLEncoder.encode(ex.getMessage(), StandardCharsets.UTF_8);
            resp.sendRedirect("html/response_handling.html?type=donor&status=error&msg=" + encodedMsg);
        }
    }
}
