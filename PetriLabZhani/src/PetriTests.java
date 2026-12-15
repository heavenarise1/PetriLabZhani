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
        Microbe m1 = new Microbe("Bob", "E.coli", 60, 1.5);
        check("Normal: constructor sets fields",
                m1.getName().equals("Bob") && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 60 && m1.getSize() == 1.5
                        && m1.getGeneration() == 1 && m1.isAlive());

        check("Normal: metabolism ceil(1.5 * 3) == 5", m1.metabolism() == 5);

        m1.eat(30);
        check("Normal: eat increases energy to 90", m1.getEnergy() == 90);

        Microbe child = m1.divide();
        check("Normal: divide splits energy and increments gen",
                child != null && m1.getEnergy() == 45 && child.getEnergy() == 45
                        && child.getGeneration() == 2 && child.getName().equals("Bob-g2"));

        PetriDish dish = new PetriDish("Lab1", 5);
        dish.add(m1);
        dish.add(child);
        int addedInTick = dish.tick();
        check("Normal: tick updates tickNumber and runs live()",
                dish.getTickNumber() == 1 && addedInTick == 0 && m1.getEnergy() == 40);

        Microbe zeroEnergy = new Microbe("Zero", "Coccus", 0, 0.5);
        check("Boundary: energy 0 is valid and alive initially",
                zeroEnergy.getEnergy() == 0 && zeroEnergy.isAlive());
        zeroEnergy.live();
        check("Boundary: live() at 0 energy kills microbe",
                !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe exactDivide = new Microbe("Edge80", "E.coli", 81, 10.0);
        Microbe edgeChild = exactDivide.divide();
        check("Boundary: energy 81 divides to 40 and 40",
                edgeChild != null && exactDivide.getEnergy() == 40 && edgeChild.getEnergy() == 40);

        exactDivide.eat(Integer.MAX_VALUE);
        check("Boundary: eat(MAX_VALUE) caps at 100 without overflow",
                exactDivide.getEnergy() == 100);

        PetriDish tinyDish = new PetriDish("Tiny", 1);
        tinyDish.add(new Microbe("Parent", "E.coli", 90, 1.0));
        int lostChildCount = tinyDish.tick();
        check("Boundary: full dish loses daughter but parent still loses half energy",
                lostChildCount == 0 && tinyDish.get(0).getEnergy() == 43 && tinyDish.getCount() == 1);

        Microbe bad = new Microbe("   ", null, -50, Double.NaN);
        check("Invalid: constructor replaces blank/null/out-of-range/NaN with defaults",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50 && bad.getSize() == 1.0);

        check("Invalid: setName rejects blank and keeps old name",
                !bad.setName("  ") && bad.getName().equals("microbe"));

        check("Invalid: setSize rejects NaN and out of range",
                !bad.setSize(Double.NaN) && !bad.setSize(10.1) && bad.getSize() == 1.0);

        zeroEnergy.eat(50);
        check("Invalid: dead microbe cannot eat",
                !zeroEnergy.eat(50) && zeroEnergy.getEnergy() == 0);

        PetriDish badDish = new PetriDish("", 0);
        check("Invalid: dish replaces blank label and capacity 0 with defaults",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10 && badDish.get(0) == null);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}