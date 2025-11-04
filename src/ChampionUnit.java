public class ChampionUnit {
    // These are 'final' because a champ's name and cost don't change
    private final String name;
    private final int cost;

    public ChampionUnit(String name, int cost) {
        this.name = name;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }

    @Override
    public String toString() {
        // This will print something like "[1-Cost] Kog'Maw"
        return "[" + cost + "-Cost] " + name;
    }
}