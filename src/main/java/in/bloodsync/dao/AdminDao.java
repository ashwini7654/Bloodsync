package in.bloodsync.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import in.bloodsync.dbutil.DBConnection;

public class AdminDao {
    public static Map<String, Integer> getAllBloodBankCount() throws SQLException {
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM blood_donors");
        Map<String, Integer> counts = new HashMap<>();
        
        if (rs.next()) {
            int totalDonors = rs.getInt(1);
            counts.put("totalDonors", totalDonors);
        }
        rs.close();
        st.close();
        
        st = conn.createStatement();
        rs = st.executeQuery("SELECT COUNT(*) FROM blood_requests WHERE status='Pending' OR status='pending'");
        if (rs.next()) {
            int totalRequests = rs.getInt(1);
            counts.put("totalRequests", totalRequests);
        }
        rs.close();
        st.close();
        
        st = conn.createStatement();
        rs = st.executeQuery("SELECT COALESCE(SUM(available_units), 0) FROM blood_stock");
        if (rs.next()) {
            int totalStock = rs.getInt(1);
            counts.put("totalStock", totalStock);
        }
        rs.close();
        st.close();
        
        return counts;
    }
}
