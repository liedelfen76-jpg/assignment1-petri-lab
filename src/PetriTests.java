public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Microbe m1 = new Microbe("Bob", "E.coli", 90, 2.0);
        check("normal constructor sets fields",
                m1.getName().equals("Bob") && m1.getEnergy() == 90 && m1.getGeneration() == 1 && m1.isAlive());

        Microbe daughter = m1.divide();
        check("normal division splits energy and increments gen",
                daughter != null && m1.getEnergy() == 45 && daughter.getEnergy() == 45
                        && daughter.getGeneration() == 2 && daughter.getName().equals("Bob-g2"));

        PetriDish dish = new PetriDish("Lab1", 5);
        dish.add(m1);
        dish.add(daughter);
        check("normal dish add and countAlive", dish.getCount() == 2 && dish.countAlive() == 2);

        m1.eat(20);
        check("normal eat increases energy", m1.getEnergy() == 65);

        // Boundary cases
        Microbe mZero = new Microbe("Zero", "Coccus", 0, 0.5);
        check("boundary energy 0 stays alive before live()", mZero.isAlive() && mZero.getEnergy() == 0);

        mZero.live();
        check("boundary live() kills microbe at 0 energy", !mZero.isAlive() && mZero.getEnergy() == 0);

        Microbe mCap = new Microbe("Cap", "Coccus", 80, 10.0);
        check("boundary energy 80 canDivide is true", mCap.canDivide());

        mCap.eat(50);
        check("boundary energy is capped at 100", mCap.getEnergy() == 100);

        // Invalid cases
        Microbe mBad = new Microbe("   ", null, -50, Double.NaN);
        check("invalid constructor values replaced with defaults",
                mBad.getName().equals("microbe") && mBad.getSpecies().equals("unknown")
                        && mBad.getEnergy() == 50 && mBad.getSize() == 1.0);

        check("invalid setName and setSize rejected",
                !mBad.setName("") && !mBad.setSize(15.0) && !mBad.setSize(Double.NaN));

        check("invalid eat with negative food or dead microbe",
                !mBad.eat(-10) && !mZero.eat(20));

        PetriDish badDish = new PetriDish("", 0);
        check("invalid dish capacity defaults to 10 and label to dish",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10 && !badDish.add(null));

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}
