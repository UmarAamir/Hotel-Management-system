package endpoint;

import Business.AccountService;
import Helper.LoginResponse;
import Helper.UserInfo;
import Helper.JwtUtil;

import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.FormParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("account")
public class AccountResource {

    AccountService service = new AccountService();

    @POST
    @Path("/login")
    @Produces(MediaType.APPLICATION_JSON)
    public LoginResponse login(@FormParam("email") String email,
                               @FormParam("password") String password) {

        UserInfo u = service.login(email, password);

        if (u == null) {
            return null;
        }

        String token = JwtUtil.generateToken(u.getUserId(), u.getEmail(), u.getRole());

        return new LoginResponse(u, token);
    }
}
