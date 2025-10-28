public class OrderDemo {
    public static void main(String[] args) {
        Orderable premiumBurger = new Burger("Premium Steak", 8.99);
        Orderable cheesyBurger = new Cheese(premiumBurger);
        System.out.println("--- New Custom Order ---");
        System.out.println("Item: " + cheesyBurger.getDescription());
        System.out.println("Price: $" + cheesyBurger.getCost());
    }
}