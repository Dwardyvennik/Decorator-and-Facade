public class Cheese implements Topping {
    private Orderable decoratedItem;
    private final String type = "Cheddar Cheese";
    private final double cheeseCost = 1.50;
    public Cheese(Orderable item) {
        this.decoratedItem = item;
    }
    @Override
    public String getDescription() {
        return decoratedItem.getDescription() + " with " + type;
    }

    @Override
    public double getCost() {
        return decoratedItem.getCost() + cheeseCost;
    }
}