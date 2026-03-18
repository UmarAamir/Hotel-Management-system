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

   
    public ReservationInfo(int reservationId, int userId, int roomId,
                           Date checkin, Date checkout,
                           int numGuests, String specialRequests) {
        this.reservationId = reservationId;
        this.userId = userId;
        this.roomId = roomId;
        this.checkin = checkin;
        this.checkout = checkout;
        this.numGuests = numGuests;
        this.specialRequests = specialRequests;
    }

    // View All Reservations manager page
    public ReservationInfo(int reservationId, int userId, int roomId,
                           Date checkin, Date checkout,
                           int numGuests, String specialRequests,
                           String guestEmail, String roomType, double price) {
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


    public int getReservationId() { return reservationId; }
    public int getUserId() { return userId; }
    public int getRoomId() { return roomId; }
    public Date getCheckin() { return checkin; }
    public Date getCheckout() { return checkout; }
    public int getNumGuests() { return numGuests; }
    public String getSpecialRequests() { return specialRequests; }

    
    public String getGuestEmail() { return guestEmail; }
    public String getRoomType() { return roomType; }
    public double getPrice() { return price; }
}
     
