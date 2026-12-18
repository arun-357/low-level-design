public class User {
    private String id;
    private String username;
    private Cart cart;

    public User(String id, String username) {
        this.id = id;
        this.username = username;
        this.cart = new Cart();
    }

    public Cart getCart() {
        return cart;
    }

    public String getId() {
        return id;
    }
}
