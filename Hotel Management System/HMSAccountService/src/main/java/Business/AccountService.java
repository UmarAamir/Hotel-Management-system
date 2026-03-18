package Business;

import Persistence.User_CRUD;
import Helper.UserInfo;

public class AccountService {

    private User_CRUD userCrud = new User_CRUD();

    public UserInfo login(String email, String password) {
        if (email == null || password == null) return null;

        email = email.trim();
        password = password.trim();

        System.out.println("LOGIN INPUT email = [" + email + "]");
        System.out.println("LOGIN INPUT password = [" + password + "]");

        UserInfo u = User_CRUD.readByEmail(email);

        if (u == null) {
            System.out.println("USER NOT FOUND");
            return null;
        }

        System.out.println("DB USER email = [" + u.getEmail() + "]");
        System.out.println("DB USER password = [" + u.getPassword() + "]");

        if (u.getPassword() == null) return null;

        boolean match = u.getPassword().trim().equals(password);
        System.out.println("PASSWORD MATCH = " + match);

        return match ? u : null;
    }
    
}