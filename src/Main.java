public class Main {
    public static void main(String[] args) {
        // 1. Invalid input validation
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input microbe: " + invalid);
        System.out.println();

        // 2. Initial colony (5 microbes, 2 species)
        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Aershen", "E.coli", 70, 1.0));
        dish.add(new Microbe("Fast", "E.coli", 85, 1.0));
        dish.add(new Microbe("Big", "Yeast", 25, 4.0));
        dish.add(new Microbe("Tiny", "Yeast", 60, 0.5));
        dish.add(new Microbe("Mid", "E.coli", 50, 2.0));

        dish.printReport();
        System.out.println();

        // 3. Simulate 8 ticks (feed on tick 1, remove dead on tick 4)
        for (int t = 1; t <= 8; t++) {
            if (t == 1) {
                dish.feedAll(20);
            }

            int born = dish.tick();
            dish.printReport();
            if (born > 0) {
                System.out.println("-> New daughters added this tick: " + born);
            }

            if (t == 4) {
                int removed = dish.removeDead();
                System.out.println("-> Removed dead microbes: " + removed);
            }
            System.out.println();
        }

        // 4. Final summary
        System.out.println("=== FINAL SUMMARY ===");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
