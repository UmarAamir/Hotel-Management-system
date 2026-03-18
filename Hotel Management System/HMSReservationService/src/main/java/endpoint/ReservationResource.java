package endpoint;

import Business.ReservationService;
import Helper.ReservationInfo;

import java.sql.Date;
import java.util.List;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.FormParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("reservations")
public class ReservationResource {

    ReservationService service = new ReservationService();

    @POST
    @Path("/create")
    @Produces(MediaType.APPLICATION_JSON)
    public ReservationInfo makeReservation(
            @FormParam("userId") int userId,
            @FormParam("roomType") String roomType,
            @FormParam("checkIn") String checkIn,
            @FormParam("checkOut") String checkOut,
            @FormParam("numGuests") int numGuests,
            @FormParam("specialRequests") String specialRequests
    ) {
        return service.makeReservation(
                userId,
                roomType,
                Date.valueOf(checkIn),
                Date.valueOf(checkOut),
                numGuests,
                specialRequests
        );
    }

    @GET
    @Path("/all")
    @Produces(MediaType.APPLICATION_JSON)
    public List<ReservationInfo> viewAllReservations() {
        return service.viewAllReservations();
    }
}