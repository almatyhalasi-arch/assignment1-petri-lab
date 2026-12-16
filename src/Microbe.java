public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    // Constructors
    public Microbe(String name, String species, int energy, double size) {
        if (name == null || name.isBlank()) {
            this.name = "microbe";
        } else {
            this.name = name;
        }

        if (species == null || species.isBlank()) {
            this.species = "unknown";
        } else {
            this.species = species;
        }

        if (energy >= 0 && energy <= 100) {
            this.energy = energy;
        } else {
            this.energy = 50;
        }

        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
        } else {
            this.size = 1.0;
        }

        this.generation = 1;
        this.alive = true;
    }

    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

    // Getters
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public int getEnergy() { return energy; }
    public double getSize() { return size; }
    public int getGeneration() { return generation; }
    public boolean isAlive() { return alive; }

    // Setters (name and size only)
    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean setSize(double size) {
        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
            return true;
        }
        return false;
    }

    // Lifecycle & division
    public boolean eat(int food) {
        if (!alive || food <= 0) {
            return false;
        }
        // Compare against remaining capacity to avoid int overflow
        if (food >= 100 - energy) {
            energy = 100;
        } else {
            energy = energy + food;
        }
        return true;
    }

    public int metabolism() {
        return (int) Math.ceil(size * 3);
    }

    public void live() {
        if (!alive) {
            return;
        }
        energy = energy - metabolism();
        if (energy <= 0) {
            energy = 0;
            alive = false;
        }
    }

    public boolean canDivide() {
        return alive && energy >= 80;
    }

    public Microbe divide() {
        if (!canDivide()) {
            return null;
        }
        energy = energy / 2;

        Microbe daughter = new Microbe(name + "-g" + (generation + 1), species, energy, size);
        // Access private field within same class
        daughter.generation = this.generation + 1;
        return daughter;
    }

    public String toString() {
        String status = alive ? "alive" : "dead";
        return name + " | " + species + " | gen " + generation + " | energy " + energy + " | size " + size + " | " + status;
    }
}
