package Baitap02;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateVitals {

    public static boolean update(int patientId, double temp, int heartRate) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE Vitals SET temperature = ?, heart_rate = ? WHERE p_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1, temp);      // nhiệt độ (double)
            ps.setInt(2, heartRate);    // nhịp tim (int)
            ps.setInt(3, patientId);    // id bệnh nhân

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}