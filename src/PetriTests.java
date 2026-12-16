public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else           { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // Normal cases
        Microbe m1 = new Microbe("Bob", "E.coli");
        check("Normal: 2-arg constructor defaults",
                m1.getName().equals("Bob") && m1.getSpecies().equals("E.coli")
                && m1.getEnergy() == 50 && m1.getSize() == 1.0
                && m1.getGeneration() == 1 && m1.isAlive());

        m1.eat(20);
        m1.live();
        check("Normal: eat and live update energy",
                m1.getEnergy() == 67 && m1.isAlive());

        Microbe parent = new Microbe("Alpha", "Yeast", 90, 1.5);
        Microbe child = parent.divide();
        check("Normal: divide splits energy and increments generation",
                child != null && parent.getEnergy() == 45
                && child.getName().equals("Alpha-g2")
                && child.getEnergy() == 45 && child.getGeneration() == 2);

        PetriDish dish = new PetriDish("Lab", 5);
        Microbe a = new Microbe("A", "E.coli", 10, 4.0); // dies after 1 tick
        Microbe b = new Microbe("B", "E.coli", 50, 1.0);
        dish.add(a);
        dish.add(b);
        dish.tick();
        int removed = dish.removeDead();
        check("Normal: removeDead shifts living left",
                removed == 1 && dish.getCount() == 1 && dish.get(0) == b && dish.get(1) == null);

        // Boundary cases
        Microbe zero = new Microbe("Zero", "E.coli", 0, 1.0);
        boolean aliveAtStart = zero.isAlive();
        zero.live();
        check("Boundary: energy 0 starts alive, dies after first live()",
                aliveAtStart && !zero.isAlive() && zero.getEnergy() == 0);

        Microbe bigEat = new Microbe("Hungry", "E.coli", 60, 1.0);
        boolean ate = bigEat.eat(Integer.MAX_VALUE);
        check("Boundary: eat(Integer.MAX_VALUE) caps at 100 without overflow",
                ate && bigEat.getEnergy() == 100);

        Microbe odd = new Microbe("Odd", "E.coli", 81, 1.0);
        Microbe oddChild = odd.divide();
        check("Boundary: divide with energy 81 gives 40 and 40",
                oddChild != null && odd.getEnergy() == 40 && oddChild.getEnergy() == 40);

        PetriDish fullDish = new PetriDish("Small", 1);
        Microbe solo = new Microbe("Solo", "E.coli", 90, 1.0);
        fullDish.add(solo);
        int added = fullDish.tick(); // dish full -> daughter dropped
        check("Boundary: full dish drops daughter but parent still halves energy",
                added == 0 && fullDish.getCount() == 1 && solo.getEnergy() == 43);

        // Invalid cases
        Microbe bad = new Microbe("   ", null, -10, Double.NaN);
        check("Invalid: constructor replaces invalid values with defaults",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                && bad.getEnergy() == 50 && bad.getSize() == 1.0);

        check("Invalid: setters reject blank name and NaN/out-of-range size",
                !bad.setName("  ") && !bad.setSize(Double.NaN) && !bad.setSize(10.5)
                && bad.getName().equals("microbe") && bad.getSize() == 1.0);

        check("Invalid: eat rejects non-positive food and dead microbe",
                !bad.eat(0) && !bad.eat(-5) && !zero.eat(20));

        PetriDish badDish = new PetriDish("", 0);
        check("Invalid: dish defaults, add(null) false, get out of bounds null",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10
                && !badDish.add(null) && badDish.get(-1) == null && badDish.get(0) == null);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
