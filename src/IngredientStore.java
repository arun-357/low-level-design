import java.util.HashMap;
import java.util.Map;

public class IngredientStore {
    private Map<IngredientType, Integer> inventory;

    public IngredientStore() {
        this.inventory = new HashMap<>();
    }

    public void refill (IngredientType type, Integer quantity) {
        inventory.put(type, quantity);
    }

    public boolean hasSufficientIngredients(CoffeeRecipe recipe) {
        for(Map.Entry<IngredientType, Integer> entry : recipe.getRequiredIngredients().entrySet()) {
           if (inventory.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
               return false;
           }
        }
        return true;
    }

    public void consumeIngredients(CoffeeRecipe recipe) {
        for (Map.Entry<IngredientType, Integer> entry : recipe.getRequiredIngredients().entrySet()) {
            inventory.put(entry.getKey(), inventory.get(entry.getKey()) - entry.getValue());
        }
    }
}
