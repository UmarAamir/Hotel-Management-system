package Helper;

public class RoomInfo {
    private int roomId;
    private String roomType;
    private String status;
    private double price;

    public RoomInfo() {
    }

    public RoomInfo(int roomId, String roomType, String status, double price) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.status = status;
        this.price = price;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}