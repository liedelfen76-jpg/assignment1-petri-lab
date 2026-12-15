public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3.0);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(new Microbe("Nursaya", "E.coli", 75, 1.0));
        dish.add(new Microbe("Alpha", "E.coli", 60, 1.5));
        dish.add(new Microbe("Titan", "Bacillus", 40, 6.0));
        dish.add(new Microbe("Tiny", "Coccus", 50, 0.5));
        dish.add(new Microbe("Nova", "Bacillus", 65, 2.0));
        dish.add(invalid);

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t <= 2) {
                dish.feedAll(25);
            }
            int added = dish.tick();
            System.out.println("--- Tick " + t + " (new daughters: " + added + ") ---");
            dish.printReport();

            if (t == 5) {
                int cleaned = dish.removeDead();
                System.out.println("Removed dead microbes: " + cleaned);
            }
            System.out.println();
        }

        System.out.println("=== Final Summary ===");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}