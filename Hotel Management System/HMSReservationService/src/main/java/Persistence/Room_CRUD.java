package Persistence;

import Helper.RoomInfo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Room_CRUD {

    // Used for MAKE RESERVATION (pick ONE available room)
    public static RoomInfo findAvailableRoom(String roomType) {

        String sql = "SELECT ROOMID, ROOMTYPE, STATUS, PRICE FROM ROOM "
                   + "WHERE ROOMTYPE = ? AND STATUS = 'Available' "
                   + "LIMIT 1";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roomType);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new RoomInfo(
                            rs.getInt("ROOMID"),
                            rs.getString("ROOMTYPE"),
                            rs.getString("STATUS"),
                            rs.getDouble("PRICE")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // SEARCH ROOMS (show all available rooms of a type)
    public static List<RoomInfo> findAvailableRooms(String roomType) {

        List<RoomInfo> rooms = new ArrayList<>();

        String sql = "SELECT ROOMID, ROOMTYPE, STATUS, PRICE FROM ROOM "
                   + "WHERE ROOMTYPE = ? AND STATUS = 'Available'";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roomType);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rooms.add(new RoomInfo(
                            rs.getInt("ROOMID"),
                            rs.getString("ROOMTYPE"),
                            rs.getString("STATUS"),
                            rs.getDouble("PRICE")
                    ));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rooms;
    }

    //mark a room unavailable after booking
    public static boolean markRoomUnavailable(int roomId) {

        String sql = "UPDATE ROOM SET STATUS = 'Unavailable' WHERE ROOMID = ?";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, roomId);
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public static boolean markRoomAvailable(int roomId) {

        String sql = "UPDATE ROOM SET STATUS = 'Available' WHERE ROOMID = ?";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, roomId);
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
