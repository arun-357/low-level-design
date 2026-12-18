import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private String id;
    private String name;
    private List<MenuItem> menuItems;

    public Restaurant(String id, String name) {
        this.id = id;
        this.name = name;
        this.menuItems = new ArrayList<>();
    }

    public void addItems(MenuItem item) {
        menuItems.add(item);
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }
}
