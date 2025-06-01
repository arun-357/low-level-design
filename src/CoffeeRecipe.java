import java.util.HashMap;
import java.util.Map;

public class CoffeeRecipe {
    private String name;
    private Map<IngredientType, Integer> requiredIngredients;

    public CoffeeRecipe(String name, Map<IngredientType, Integer> requiredIngredients) {
        this.name = name;
        this.requiredIngredients = requiredIngredients;
    }

    public String getName() {
        return name;
    }

    public Map<IngredientType, Integer> getRequiredIngredients() {
        return requiredIngredients;
    }
}
