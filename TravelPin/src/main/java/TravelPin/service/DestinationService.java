package TravelPin.service;

import TravelPin.dao.DestinationDAO;
import TravelPin.entity.Destination;

public class DestinationService {

    DestinationDAO dao = new DestinationDAO();

    public void addDestination(int id, String name, String location) {
        dao.addDestination(new Destination(id, name, location));
    }

    public void viewDestinations() {
        dao.viewDestinations();
    }

    public void updateDestination(int id, String name, String location) {
        dao.updateDestination(id, name, location);
    }

    public void deleteDestination(int id) {
        dao.deleteDestination(id);
    }
}