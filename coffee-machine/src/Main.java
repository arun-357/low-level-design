import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        VendingMachine m = new VendingMachine();

        Map<IngredientType, Integer> milkIngredient = new HashMap<>();
        milkIngredient.put(IngredientType.MILK, 1);
        CoffeeRecipe milk = new CoffeeRecipe("Milk", milkIngredient);

        Payment payment = new Payment(10);

        m.addRecipe("Milk", milk);
        m.refillIngredient(IngredientType.MILK, 10);
        m.dispenseCoffee("Milk", payment);
    }
}