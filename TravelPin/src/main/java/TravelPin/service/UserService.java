package TravelPin.service;

import TravelPin.dao.UserDAO;
import TravelPin.entity.User;

public class UserService {

    UserDAO dao = new UserDAO();

    public void addUser(int id, String name, String email) {
        User user = new User(id, name, email);
        dao.addUser(user);
    }
}