public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3.0);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(invalid);
        dish.add(new Microbe("Zhangir", "E.coli", 75, 1.0));
        dish.add(new Microbe("Titan", "Bacillus", 45, 5.0));
        dish.add(new Microbe("Tiny", "Coccus", 60, 0.5));
        dish.add(new Microbe("Alpha", "E.coli", 70, 1.5));
        dish.add(new Microbe("Beta", "Spirillum", 55, 2.0));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t == 1 || t == 2) {
                dish.feedAll(15);
            }
            int born = dish.tick();
            int deadRemoved = dish.removeDead();
            System.out.printf("--- After tick %d (born: %d, removed dead: %d) ---%n",
                    t, born, deadRemoved);
            dish.printReport();
            System.out.println();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}