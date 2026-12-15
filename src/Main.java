public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Rauan", "E.coli", 70, 1.0));
        dish.add(new Microbe("Anna", "E.coli", 60, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 40, 0.5));
        dish.add(new Microbe("Big", "Yeast", 30, 4.0));
        dish.add(new Microbe("Yeasty", "Yeast", 85, 2.0));
        dish.add(new Microbe("Sprout", "Yeast", 50, 1.5));
        dish.add(invalid);

        dish.printReport();

        for (int t = 1; t <= 8; t++) {
            if (t <= 3) {
                dish.feedAll(15);
            }
            int born = dish.tick();
            System.out.println("born: " + born);
            dish.printReport();
            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("removed dead: " + removed);
            }
        }

        System.out.println();
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}