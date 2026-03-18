package Business;

import Helper.RoomInfo;
import Persistence.Room_CRUD;
import java.util.List;

public class RoomService {

    public List<RoomInfo> searchRooms(String roomType) {
        if (roomType == null) return null;

        return Room_CRUD.findAvailableRooms(roomType.trim());
    }
}