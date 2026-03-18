package endpoint;

import Business.RoomService;
import Helper.RoomInfo;

import java.util.List;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;

@Path("rooms")
public class RoomResource {

    RoomService service = new RoomService();

    @GET
    @Path("/search")
    @Produces(MediaType.APPLICATION_JSON)
    public List<RoomInfo> searchRooms(@QueryParam("roomType") String roomType) {
        return service.searchRooms(roomType);
    }
}