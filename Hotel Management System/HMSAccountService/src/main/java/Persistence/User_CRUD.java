package Persistence;

import Helper.UserInfo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class User_CRUD {

    public static UserInfo readByEmail(String email) {
        String sql = "SELECT USERID, FIRSTNAME, LASTNAME, EMAIL, PASSWORD, ADDRESS, ROLE " +
                     "FROM USERS WHERE EMAIL = ?";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;

                return new UserInfo(
                        rs.getInt("USERID"),
                        rs.getString("FIRSTNAME"),
                        rs.getString("LASTNAME"),
                        rs.getString("EMAIL"),
                        rs.getString("PASSWORD"),
                        rs.getString("ADDRESS"),
                        rs.getString("ROLE")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
