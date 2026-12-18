import java.util.HashMap;
import java.util.Map;

public class VendingMachine {
    private IngredientStore store;
    private Map<String, CoffeeRecipe> recipes;
    private Dispenser dispenser;
    private PaymentProcessor paymentProcessor;

    public VendingMachine() {
        this.store = new IngredientStore();
        this.recipes = new HashMap<>();
        this.dispenser = new Dispenser();
        this.paymentProcessor = new PaymentProcessor();
    }

    public void addRecipe(String name, CoffeeRecipe recipe) {
        recipes.put(name, recipe);
    }

    public void refillIngredient (IngredientType type, int quantity) {
        store.refill(type, quantity);
    }

    public void dispenseCoffee(String name, Payment payment) {
        CoffeeRecipe recipe = recipes.get(name);

        if (recipe == null) {
            System.out.println("No such coffee.");
        }

        if (!store.hasSufficientIngredients(recipe)) {
            System.out.println("Insufficient ingredients.");
        }

        int price = calculatePrice(recipe);
        System.out.println("Price: $" + price);
        if (!paymentProcessor.processPayment(payment, price)) {
            System.out.println("Payment failed. Please insert at least: " + price);
            return;
        }

        store.consumeIngredients(recipe);
        dispenser.dispense(name);
        int change = paymentProcessor.calculateChange(payment, price);
        System.out.println("Change: $" + change);
    }

    public int calculatePrice (CoffeeRecipe recipe) {
        return recipe.getRequiredIngredients().values().stream().mapToInt(v -> v * 10).sum();
    }
}
