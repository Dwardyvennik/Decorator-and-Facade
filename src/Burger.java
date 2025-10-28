public class Burger implements Orderable {
    private String name;
    private double baseCost;
    public Burger(String name, double baseCost) {
        this.name = name;
        this.baseCost = baseCost;
    }
    @Override
    public String getDescription() {
        return name + " Burger (Base)";
    }
    @Override
    public double getCost() {
        return baseCost;
    }
}