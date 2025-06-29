import java.util.HashMap;
import java.util.Map;

public class GuestManager {
    private static GuestManager instance;
    private Map<String, Guest> guests;

    private GuestManager () {
        guests = new HashMap<>();
    }

    public static GuestManager getInstance() {
        if (instance == null) {
            instance = new GuestManager();
        }
        return instance;
    }

    public void registerGuest(String guestId, String name) {
        guests.put(guestId, new Guest(guestId, name));
    }

    public Guest getGuest(String guestId) {
        return guests.get(guestId);
    }
}
