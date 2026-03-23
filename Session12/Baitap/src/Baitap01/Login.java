package Baitap01;
import java.sql.*;

public class Login {
    public static boolean login(String code, String pass) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM Doctors WHERE code = ? AND pass = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, code);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}