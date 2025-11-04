import java.security.SecureRandom;
import java.util.Arrays;

public class ChampionPool {
    private static final SecureRandom randomNumbers = new SecureRandom();

    // Simple pool build, could be expanded
    private static final int COPIES_OF_1_COST = 15; // Real TFT has 29
    private static final int COPIES_OF_3_COST = 10; // Real TFT has 18

    // Define the champions for our pool
    private static final String[] TIER_1_CHAMPS = {"Kog'Maw", "Malphite", "Caitlyn"};
    private static final String[] TIER_3_CHAMPS = {"Yone", "Alune", "Udyr"};

    // Calculate the total size of our champion pool
    private static final int TOTAL_UNITS = (TIER_1_CHAMPS.length * COPIES_OF_1_COST) +
            (TIER_3_CHAMPS.length * COPIES_OF_3_COST);

    private ChampionUnit[] pool = new ChampionUnit[TOTAL_UNITS];
    private int currentUnitIndex = 0; // Index of the next unit to be dealt

    // Constructor fills the pool with champions
    public ChampionPool() {
        int poolIndex = 0; // A counter to fill the pool array

        // Add all 1-cost units (15 copies of each)
        for (String name : TIER_1_CHAMPS) {
            for (int i = 0; i < COPIES_OF_1_COST; i++) {
                pool[poolIndex++] = new ChampionUnit(name, 1);
            }
        }

        // Add all 3-cost units (10 copies of each)
        for (String name : TIER_3_CHAMPS) {
            for (int i = 0; i < COPIES_OF_3_COST; i++) {
                pool[poolIndex++] = new ChampionUnit(name, 3);
            }
        }
    }

    // Randomizes the order of all champions in the pool
    public void shuffle() {
        currentUnitIndex = 0; // Reset to the "top" of the pool

        // Standard Fisher-Yates shuffle
        for (int first = 0; first < pool.length; first++) {
            // Select a random number between 0 and (TOTAL_UNITS - 1)
            int second = randomNumbers.nextInt(TOTAL_UNITS);

            // Swap the current unit with the randomly selected unit
            ChampionUnit temp = pool[first];
            pool[first] = pool[second];
            pool[second] = temp;
        }
    }

    // Pulls the top unit from the shuffled pool
    public ChampionUnit dealUnit() {
        // Check if there are still units left in the pool
        if (currentUnitIndex < pool.length) {
            return pool[currentUnitIndex++]; // Return the current unit and move to the next
        } else {
            return null; // Return null if the pool is empty
        }
    }

    // --- I added this main method so you can TEST your code ---
    public static void main(String[] args) {
        ChampionPool pool = new ChampionPool();
        pool.shuffle(); // Shuffle the pool!

        System.out.println("--- TFT SHOP SIMULATOR ---");
        System.out.println("Total units in pool: " + TOTAL_UNITS);
        System.out.println("Pool composition: " + (TIER_1_CHAMPS.length * COPIES_OF_1_COST) + " 1-costs and " +
                (TIER_3_CHAMPS.length * COPIES_OF_3_COST) + " 3-costs.");

        // --- Let's simulate rolling 5 shops ---
        System.out.println("\n--- ROLLING 5 SHOPS (5 units each) ---");

        for (int shop = 1; shop <= 5; shop++) {
            System.out.println("\n--- Shop Roll " + shop + " ---");
            ChampionUnit[] currentShop = new ChampionUnit[5];

            for (int i = 0; i < 5; i++) {
                currentShop[i] = pool.dealUnit(); // "Deal" a unit from the pool
            }

            // Print the shop
            System.out.println(Arrays.toString(currentShop));
        }

        System.out.println("\n" + pool.currentUnitIndex + " units have been removed from the pool.");
    }
}