package Helper;

import java.sql.Date;

public class ReservationInfo {
    private int reservationId;
    private int userId;
    private int roomId;
    private Date checkin;
    private Date checkout;
    private int numGuests;
    private String specialRequests;
    private String guestEmail;
    private String roomType;
    private double price;

    public ReservationInfo() {
    }

    public ReservationInfo(int reservationId, int userId, int roomId, Date checkin, Date checkout,
                           int numGuests, String specialRequests, String guestEmail,
                           String roomType, double price) {
        this.reservationId = reservationId;
        this.userId = userId;
        this.roomId = roomId;
        this.checkin = checkin;
        this.checkout = checkout;
        this.numGuests = numGuests;
        this.specialRequests = specialRequests;
        this.guestEmail = guestEmail;
        this.roomType = roomType;
        this.price = price;
    }

    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public Date getCheckin() {
        return checkin;
    }

    public void setCheckin(Date checkin) {
        this.checkin = checkin;
    }

    public Date getCheckout() {
        return checkout;
    }

    public void setCheckout(Date checkout) {
        this.checkout = checkout;
    }

    public int getNumGuests() {
        return numGuests;
    }

    public void setNumGuests(int numGuests) {
        this.numGuests = numGuests;
    }

    public String getSpecialRequests() {
        return specialRequests;
    }

    public void setSpecialRequests(String specialRequests) {
        this.specialRequests = specialRequests;
    }

    public String getGuestEmail() {
        return guestEmail;
    }

    public void setGuestEmail(String guestEmail) {
        this.guestEmail = guestEmail;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}