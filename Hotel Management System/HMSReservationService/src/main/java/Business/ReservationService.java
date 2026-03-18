package Business;

import Helper.ReservationInfo;
import Helper.RoomInfo;
import Persistence.Reservation_CRUD;
import Persistence.Room_CRUD;

import java.sql.Date;
import java.util.List;

public class ReservationService {

    public ReservationInfo makeReservation(
            int userId,
            String roomType,
            Date checkIn,
            Date checkOut,
            int numGuests,
            String specialRequests
    ) {
        if (roomType == null || checkIn == null || checkOut == null) return null;

        roomType = roomType.trim();

        if (!checkOut.after(checkIn)) {
            return null;
        }

        RoomInfo room = Room_CRUD.findAvailableRoom(roomType);
        if (room == null) return null;

        ReservationInfo info = new ReservationInfo(
                0,
                userId,
                room.getRoomId(),
                checkIn,
                checkOut,
                numGuests,
                specialRequests
        );

        int newId = Reservation_CRUD.create(info);
        if (newId == -1) return null;

        boolean updated = Room_CRUD.markRoomUnavailable(room.getRoomId());
        if (!updated) {
            System.out.println("WARNING: Reservation created but room status was not updated.");
        }

        return new ReservationInfo(
                newId,
                userId,
                room.getRoomId(),
                checkIn,
                checkOut,
                numGuests,
                specialRequests
        );
    }

    public List<ReservationInfo> viewAllReservations() {
        return Reservation_CRUD.getAllReservations();
    }
}