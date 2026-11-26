package patterns.graphs.topologicalsort;

import java.util.*;

//https://leetcode.com/problems/find-all-possible-recipes-from-given-supplies/
public class FindAllRecipes {
    // A notebook to store the status of every item:
    // null  = Never checked
    // false = Currently cooking (OR impossible)
    // true  = Successfully cooked
    private Map<String, Boolean> memo = new HashMap<>();
    private Map<String, List<String>> recipeBook = new HashMap<>();

    //* * <p><b>ASCII Visualization: The Call Stack</b></p>
    // * <pre>
    // * CALL STACK (Vertical)              MEMOIZATION MAP (State)
    // * |                  |              |                      |
    // * |  dfs("Flour")    | --(Found!)-->| "Flour"   : TRUE     | (Initial Supply)
    // * |  dfs("Bread")    | --(Wait)---->| "Bread"   : FALSE* | (*Currently processing)
    // * |  dfs("Sandwich") | --(Wait)---->| "Sandwich": FALSE* |
    // * +------------------+              +----------------------+
    // * |
    // * v (After Flour & Yeast confirm TRUE)
    // * * |                  |              |                      |
    // * |  dfs("Sandwich") | --(Resumes)->| "Bread"   : TRUE     | (Now confirmed)
    // * +------------------+              | "Sandwich": FALSE* |
    // * </pre>
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        // 1. Fill the pantry with raw supplies
        for (String s : supplies) memo.put(s, true);

        // 2. Map recipes to their ingredients for quick lookup
        for (int i = 0; i < recipes.length; i++) {
            recipeBook.put(recipes[i], ingredients.get(i));
        }

        List<String> result = new ArrayList<>();
        // 3. Try to cook every recipe in the book
        for (String recipe : recipes) {
            if (canCook(recipe)) {
                result.add(recipe);
            }
        }
        return result;
    }

    private boolean canCook(String item) {
        // If we've seen this item before, return the recorded result
        if (memo.containsKey(item)) return memo.get(item);

        // If it's not a supply AND not in our recipe book, it's impossible
        if (!recipeBook.containsKey(item)) return false;

        // "LOCK" the recipe: Mark as false while investigating to catch circular loops
        memo.put(item, false);

        // Check if every single ingredient is available/cookable
        for (String ingredient : recipeBook.get(item)) {
            if (!canCook(ingredient)) {
                return false; // memo stays false
            }
        }

        // "UNLOCK" the recipe: All ingredients passed!
        memo.put(item, true);
        return true;
    }

    /**
     * tricky Topological
     */
    public List<String> findAllRecipesTopological(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        int n = recipes.length;

        // 1. Quick lookups
        Set<String> availableSupplies = new HashSet<>();
        Collections.addAll(availableSupplies, supplies);

        Map<String, Integer> recipeToIndex = new HashMap<>();
        for (int i = 0; i < n; i++) {
            recipeToIndex.put(recipes[i], i);
        }

        // 2. Build the Dependency Graph
        // Key: The ingredient/recipe we are waiting for
        // Value: List of recipes that depend on it
        Map<String, List<String>> dependents = new HashMap<>();
        int[] missingIngredientsCount = new int[n];

        //Recipes: ["Bread", "Sandwich"]
        //Ingredients: [["Flour", "Yeast"], ["Bread", "Meat"]]
        //Supplies: ["Flour", "Yeast", "Meat"] (Notice: We are missing Bread!)

        //The code looks at the ingredients for Bread: Flour and Yeast.
        //Is Flour in supplies? Yes.
        //Is Yeast in supplies? Yes.
        //Result: missingIngredientsCount[0] stays 0. Bread is ready to cook immediately!
        //2. Processing "Sandwich" (Index 1)
        //The code looks at the ingredients for Sandwich: Bread and Meat.
        //Is Meat in supplies? Yes.
        //Is Bread in supplies? No.
        //Action: Since Bread is missing, the code does two things:
        //Add a dependency: It adds Sandwich to the list of things waiting for Bread.
        //dependents: { "Bread" -> ["Sandwich"] }
        //Increase "Missing" count: It notes that Sandwich is waiting on 1 thing.
        //missingIngredientsCount[1] = 1

        for (int i = 0; i < n; i++) {
            for (String ingredient : ingredients.get(i)) {
                // If we don't have the ingredient in our starting supplies,
                // it must be a recipe we have to cook first.
                if (!availableSupplies.contains(ingredient)) {
                    dependents.computeIfAbsent(ingredient, k -> new ArrayList<>()).add(recipes[i]);
                    missingIngredientsCount[i]++;
                }
            }
        }

        //This is the "Assembly Line" in action. Once a recipe is finished, it acts as a signal to all the recipes "downstream" that one of their requirements has been met.
        //Continuing with our Bread and Sandwich example, here is how that specific block of code handles the hand-off:
        //1. The Setup (Before this block runs)
        //Bread was already in the readyToCook queue because its missingIngredientsCount was 0.
        //Sandwich is sitting on the sidelines with a missingIngredientsCount of 1 (it's waiting for Bread).
        //Our dependency map looks like this: {"Bread" -> ["Sandwich"]}.
        Queue<String> readyToCook = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (missingIngredientsCount[i] == 0) {
                readyToCook.add(recipes[i]);
            }
        }

        //* * <p><b>ASCII Visualization:</b></p>
        // * <pre>
        // * [ Ready Queue ]           [ Dependency Map ]            [ Missing Counts ]
        // * +-----------+             +------------------+          +------------------+
        // * |  "Bread"  | --poll-->   | Bread: [Sandwich]|          | Sandwich: [ 1 ]  |
        // * +-----------+             +--------|---------+          +--------|---------+
        // * |                             |
        // * | (Unlocks)                   | (Decrement)
        // * v                             v
        // * [ Ready Queue ]           [ Result List ]               [ Missing Counts ]
        // * +-----------+             +------------+                +------------------+
        // * | "Sandwich"| <--add--    |  "Bread"   |                | Sandwich: [ 0 ]  |
        // * +-----------+             +------------+                +------------------+
        // * </pre>
        List<String> result = new ArrayList<>();
        while (!readyToCook.isEmpty()) {
            String finishedRecipe = readyToCook.poll();
            result.add(finishedRecipe);

            // Does anyone need what we just cooked?
            if (dependents.containsKey(finishedRecipe)) {
                for (String waitingRecipe : dependents.get(finishedRecipe)) {
                    int idx = recipeToIndex.get(waitingRecipe);
                    missingIngredientsCount[idx]--;

                    // If all ingredients for the waiting recipe are now ready
                    if (missingIngredientsCount[idx] == 0) {
                        readyToCook.add(waitingRecipe);
                    }
                }
            }
        }

        return result;
    }
}
