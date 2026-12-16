public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    // Constructor
    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }

        int validCapacity;
        if (capacity >= 1 && capacity <= 100) {
            validCapacity = capacity;
        } else {
            validCapacity = 10;
        }
        this.slots = new Microbe[validCapacity];
        this.count = 0;
        this.tickNumber = 0;
    }

    // Getters
    public String getLabel() { return label; }
    public int getCount() { return count; }
    public int getTickNumber() { return tickNumber; }
    public int getCapacity() { return slots.length; }

    // Dish operations
    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) {
            return false;
        }
        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if (index >= 0 && index < count) {
            return slots[index];
        }
        return null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int tick() {
        // 1. Advance tick
        tickNumber++;

        // 2. Live
        int before = count;
        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        // 3. Divide
        int added = 0;
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null) {
                if (add(daughter)) {
                    added++;
                }
            }
        }

        // 4. Return added count
        return added;
    }

    // Queries & cleanup
    public int countAlive() {
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (best == null || slots[i].getEnergy() > best.getEnergy()) {
                    best = slots[i];
                }
            }
        }
        return best;
    }

    public double averageEnergy() {
        int sum = 0;
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum += slots[i].getEnergy();
                aliveCount++;
            }
        }
        if (aliveCount == 0) {
            return 0.0;
        }
        return (double) sum / aliveCount;
    }

    public int removeDead() {
        // Shift living microbes left and clear trailing slots
        int write = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[write] = slots[i];
                write++;
            }
        }
        int removed = count - write;

        for (int i = write; i < count; i++) {
            slots[i] = null;
        }
        count = write;
        return removed;
    }

    // Reporting
    public void printReport() {
        System.out.println(label + " | tick " + tickNumber + " | "
                + countAlive() + " alive / " + count + " in dish (capacity " + slots.length + ")");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + slots[i].toString());
        }
    }

    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, avg energy %.1f",
                label, count, slots.length, countAlive(), averageEnergy());
    }
}
