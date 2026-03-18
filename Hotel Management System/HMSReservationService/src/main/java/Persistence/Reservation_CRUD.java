package Persistence;

import Helper.ReservationInfo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Reservation_CRUD {

    // CREATE RESERVATION
    public static int create(ReservationInfo info) {

        String sql = "INSERT INTO RESERVATION (USERID, ROOMID, CHECKIN, CHECKOUT, NUMGUESTS, SPECIALREQUESTS) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, info.getUserId());
            ps.setInt(2, info.getRoomId());
            ps.setDate(3, info.getCheckin());
            ps.setDate(4, info.getCheckout());
            ps.setInt(5, info.getNumGuests());
            ps.setString(6, info.getSpecialRequests());

            int rows = ps.executeUpdate();
            if (rows == 0) return -1;

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
                return -1;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    // VIEW ALL RESERVATIONS (Manager)
    public static List<ReservationInfo> getAllReservations() {

        List<ReservationInfo> list = new ArrayList<>();

        String sql =
            "SELECT r.RESERVATIONID, r.USERID, r.ROOMID, r.CHECKIN, r.CHECKOUT, r.NUMGUESTS, r.SPECIALREQUESTS, " +
            "u.EMAIL AS GUESTEMAIL, rm.ROOMTYPE, rm.PRICE " +
            "FROM RESERVATION r " +
            "JOIN USERS u ON r.USERID = u.USERID " +
            "JOIN ROOM rm ON r.ROOMID = rm.ROOMID " +
            "ORDER BY r.RESERVATIONID DESC";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ReservationInfo info = new ReservationInfo(
                        rs.getInt("RESERVATIONID"),
                        rs.getInt("USERID"),
                        rs.getInt("ROOMID"),
                        rs.getDate("CHECKIN"),
                        rs.getDate("CHECKOUT"),
                        rs.getInt("NUMGUESTS"),
                        rs.getString("SPECIALREQUESTS"),
                        rs.getString("GUESTEMAIL"),
                        rs.getString("ROOMTYPE"),
                        rs.getDouble("PRICE")
                );

                list.add(info);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
