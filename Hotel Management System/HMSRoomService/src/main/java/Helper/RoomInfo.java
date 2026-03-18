package Helper;

public class RoomInfo {

    private int roomId;
    private String roomType;
    private String status;
    private double price;

    public RoomInfo(int roomId, String roomType, String status, double price) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.status = status;
        this.price = price;
    }

    public int getRoomId() { return roomId; }
    public String getRoomType() { return roomType; }
    public String getStatus() { return status; }
    public double getPrice() { return price; }
}
