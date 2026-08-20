package in.bloodsync.servlet;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

import in.bloodsync.dao.BloodRequestDao;
import in.bloodsync.dbutil.EmailService;
import in.bloodsync.pojo.BloodRequestPojo;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HospitalRequestServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String hospitalName = req.getParameter("hospital_name");
        String bloodType = req.getParameter("blood_type");
        String strUnit = req.getParameter("blood_units");
        int bloodUnits = 0;
        try {
            bloodUnits = Integer.parseInt(strUnit);
        } catch (NumberFormatException e) {
            bloodUnits = 1;
        }
        String urgency = req.getParameter("urgency_level");
        String email = req.getParameter("email");
        
        BloodRequestPojo request = new BloodRequestPojo();
        request.setHospitalName(hospitalName);
        request.setBloodType(bloodType);
        request.setRequestedUnits(bloodUnits);
        request.setUrgency(urgency);
        request.setEmail(email);

        try {
            boolean ans = BloodRequestDao.addBloodRequest(request);  
            if (ans) {
                try {
                    EmailService.sendHospitalRequestEmail(email, hospitalName, bloodType, bloodUnits, urgency);
                } catch (Throwable t) {
                    System.err.println("Email notification error: " + t.getMessage());
                }
                resp.sendRedirect("html/response_handling.html?type=hospital&status=success");
            } else {
                resp.sendRedirect("html/response_handling.html?type=hospital&status=failed");
            }
        } catch (SQLException ex) {
            String encodedMsg = URLEncoder.encode(ex.getMessage(), StandardCharsets.UTF_8);
            resp.sendRedirect("html/response_handling.html?type=hospital&status=error&msg=" + encodedMsg);
        }
    }
}
