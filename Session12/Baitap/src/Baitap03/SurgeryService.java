package Baitap03;

import java.sql.*;

public class SurgeryService {

    public static void getSurgeryFee(int surgeryId) {
        try {
            Connection conn = DBConnection.getConnection();

            // Gọi Stored Procedure
            String sql = "{CALL GET_SURGERY_FEE(?, ?)}";
            CallableStatement cs = conn.prepareCall(sql);

            // Set tham số IN
            cs.setInt(1, surgeryId);

            // Đăng ký tham số OUT (DECIMAL)
            cs.registerOutParameter(2, Types.DECIMAL);

            // Thực thi
            cs.execute();

            // Lấy kết quả OUT
            double totalCost = cs.getDouble(2);

            System.out.println("Chi phí phẫu thuật: " + totalCost);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}