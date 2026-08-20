package in.bloodsync.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import in.bloodsync.dbutil.DBConnection;
import in.bloodsync.pojo.BloodDonorPojo;

public class BloodDonorDao {
    private static Connection conn;

    public static boolean addDonor(BloodDonorPojo donorPojo) throws SQLException {
        conn = DBConnection.getConnection();
        try {
            String query = "INSERT INTO blood_donors(name, blood_type, city, contact, email) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(query)) {
                ps.setString(1, donorPojo.getName());
                ps.setString(2, donorPojo.getBloodType());
                ps.setString(3, donorPojo.getCity());
                ps.setString(4, donorPojo.getContact());
                ps.setString(5, donorPojo.getEmail());
                int result = ps.executeUpdate();
                return result > 0;
            }
        } catch (SQLException e) {
            // Fallback if 'email' column is missing in MySQL table
            String fallbackQuery = "INSERT INTO blood_donors(name, blood_type, city, contact) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(fallbackQuery)) {
                ps.setString(1, donorPojo.getName());
                ps.setString(2, donorPojo.getBloodType());
                ps.setString(3, donorPojo.getCity());
                ps.setString(4, donorPojo.getContact());
                int result = ps.executeUpdate();
                return result > 0;
            }
        }
    }

    public static List<BloodDonorPojo> getAllDonors() throws SQLException {
        conn = DBConnection.getConnection();
        String query = "SELECT * FROM blood_donors";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(query);
        List<BloodDonorPojo> donors = new ArrayList<>();
        
        while (rs.next()) {
            BloodDonorPojo donor = new BloodDonorPojo();
            donor.setDonorId(rs.getInt("donor_id"));
            donor.setName(rs.getString("name"));
            donor.setBloodType(rs.getString("blood_type"));
            donor.setCity(rs.getString("city"));
            donor.setContact(rs.getString("contact"));
            
            try {
                donor.setEmail(rs.getString("email"));
            } catch (SQLException e) {
                donor.setEmail("N/A");
            }

            try {
                donor.setBloodUnit(rs.getInt("blood_units"));
            } catch (SQLException e) {
                try {
                    donor.setBloodUnit(rs.getInt("blood_unit"));
                } catch (SQLException ex) {
                    donor.setBloodUnit(0);
                }
            }
            donors.add(donor);
        }
        st.close();
        rs.close();
        return donors;
    }

    public static boolean deleteDonor(int id) throws SQLException {
        conn = DBConnection.getConnection();
        String query = "DELETE FROM blood_donors WHERE donor_id = ?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, id);

        int executeUpdate = ps.executeUpdate();
        ps.close();
        return executeUpdate > 0;
    }

    public static boolean updateDonor(int id, int units) throws SQLException {
        conn = DBConnection.getConnection();
        String updateDonorQuery;
        try {
            updateDonorQuery = "UPDATE blood_donors SET blood_units = ? WHERE donor_id = ?";
            PreparedStatement testPs = conn.prepareStatement(updateDonorQuery);
            testPs.setInt(1, units);
            testPs.setInt(2, id);
            testPs.close();
        } catch (SQLException e) {
            updateDonorQuery = "UPDATE blood_donors SET blood_unit = ? WHERE donor_id = ?";
        }

        conn.setAutoCommit(false);
        try {
            PreparedStatement ps = conn.prepareStatement(updateDonorQuery);
            ps.setInt(1, units);
            ps.setInt(2, id);
            int ans = ps.executeUpdate();
            ps.close();

            int updateStock = BloodStockDao.updateStock(id, units);
            if (ans > 0 && updateStock > 0) {
                conn.commit();
                conn.setAutoCommit(true);
                return true;
            } else {
                conn.rollback();
                conn.setAutoCommit(true);
                return false;
            }
        } catch (SQLException ex) {
            conn.rollback();
            conn.setAutoCommit(true);
            throw ex;
        }
    }
}
