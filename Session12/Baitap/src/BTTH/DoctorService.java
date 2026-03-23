package BTTH;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorService {

    // Task 1: Tìm theo chuyên khoa
    public static List<Doctor> findDoctorBySpecialty(String specialty) {
        List<Doctor> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT * FROM Doctors WHERE specialty = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, specialty);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Doctor d = new Doctor(
                        rs.getInt("doctor_id"),
                        rs.getString("full_name"),
                        rs.getString("specialty"),
                        rs.getInt("experience_years"),
                        rs.getDouble("base_salary"),
                        rs.getString("password")
                );
                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Task 2: Update password
    public static boolean updatePassword(int id, String newPass) {

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "UPDATE Doctors SET password = ? WHERE doctor_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, newPass);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Task 3: Gọi Stored Procedure
    public static double calculateDutyFee(int id) {

        double fee = 0;

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "{CALL calculate_duty_fee(?, ?)}";
            CallableStatement cs = conn.prepareCall(sql);

            cs.setInt(1, id); // IN
            cs.registerOutParameter(2, Types.DOUBLE); // OUT

            cs.execute();

            fee = cs.getDouble(2);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return fee;
    }
}