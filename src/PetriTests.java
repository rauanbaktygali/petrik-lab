public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else           { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        //normal cases
        Microbe m = new Microbe("Bob", "E.coli");
        check("default energy is 50", m.getEnergy() == 50);
        check("default size is 1.0", m.getSize() == 1.0);
        check("new microbe is gen 1 and alive", m.getGeneration() == 1 && m.isAlive());

        m.eat(20);
        check("eat adds energy", m.getEnergy() == 70);
        check("metabolism of size 1.5 is 5", new Microbe("a", "b", 50, 1.5).metabolism() == 5);

        Microbe bob = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe girl = bob.divide();
        check("parent keeps half energy", bob.getEnergy() == 45);
        check("daughter has same energy", girl != null && girl.getEnergy() == 45);
        check("daughter name and generation",
                girl != null && girl.getName().equals("Bob-g2") && girl.getGeneration() == 2);

        PetriDish dish = new PetriDish("D", 5);
        dish.add(new Microbe("Bob", "E.coli", 90, 1.0));
        check("tick returns number of daughters", dish.tick() == 1);
        check("dish count grows after division", dish.getCount() == 2);

        //boundary cases
        check("energy 0 is valid", new Microbe("a", "b", 0, 1.0).getEnergy() == 0);
        check("energy 100 is valid", new Microbe("a", "b", 100, 1.0).getEnergy() == 100);
        Microbe full = new Microbe("a", "b", 95, 1.0);
        full.eat(Integer.MAX_VALUE);
        check("eat caps energy at 100 even for huge food", full.getEnergy() == 100);
        check("size 0.5 and 10.0 are valid",
                new Microbe("a", "b", 50, 0.5).getSize() == 0.5
                        && new Microbe("a", "b", 50, 10.0).getSize() == 10.0);
        check("energy 80 can divide, 79 cannot",
                new Microbe("a", "b", 80, 1.0).canDivide()
                        && !new Microbe("a", "b", 79, 1.0).canDivide());
        Microbe odd = new Microbe("a", "b", 81, 1.0);
        Microbe odd2 = odd.divide();
        check("energy 81 splits 40 and 40", odd.getEnergy() == 40 && odd2.getEnergy() == 40);
        Microbe dying = new Microbe("a", "b", 3, 1.0);
        dying.live();
        check("energy reaching exactly 0 means dead", dying.getEnergy() == 0 && !dying.isAlive());
        check("dish capacity 1 and 100 are valid",
                new PetriDish("a", 1).getCapacity() == 1
                        && new PetriDish("a", 100).getCapacity() == 100);
        PetriDish tiny = new PetriDish("a", 1);
        tiny.add(new Microbe("a", "b"));
        check("add to a full dish fails", !tiny.add(new Microbe("c", "d")));

        //invalid cases
        Microbe bad = new Microbe("  ", null, 500, -3);
        check("blank name becomes microbe", bad.getName().equals("microbe"));
        check("null species becomes unknown", bad.getSpecies().equals("unknown"));
        check("energy 500 becomes 50", bad.getEnergy() == 50);
        check("size -3 becomes 1.0", bad.getSize() == 1.0);
        check("NaN size in constructor becomes 1.0",
                new Microbe("a", "b", 50, Double.NaN).getSize() == 1.0);
        check("setName blank is rejected", !m.setName("   ") && m.getName().equals("Bob"));
        check("setSize NaN and 11 are rejected",
                !m.setSize(Double.NaN) && !m.setSize(11.0) && m.getSize() == 1.0);
        check("eat with food <= 0 is rejected", !m.eat(0) && !m.eat(-5));
        check("dead microbe cannot eat", !dying.eat(10));
        check("dish capacity 0 and 101 become 10",
                new PetriDish("a", 0).getCapacity() == 10
                        && new PetriDish("a", 101).getCapacity() == 10);
        check("add null is rejected", !new PetriDish("a", 3).add(null));
        check("get with bad index returns null",
                dish.get(-1) == null && dish.get(dish.getCount()) == null);

        //dish logic
        PetriDish d2 = new PetriDish("D2", 5);
        d2.add(new Microbe("Dies", "x", 2, 1.0));
        d2.add(new Microbe("Lives", "x", 50, 1.0));
        d2.tick();
        check("removeDead returns 1", d2.removeDead() == 1);
        check("survivor moves left, no gap",
                d2.get(0).getName().equals("Lives") && d2.get(1) == null && d2.getCount() == 1);

        PetriDish d3 = new PetriDish("D3", 5);
        Microbe first = new Microbe("First", "x", 60, 1.0);
        d3.add(first);
        d3.add(new Microbe("Second", "x", 60, 1.0));
        check("strongest returns first on tie", d3.strongest() == first);
        check("average energy of empty dish is 0.0", new PetriDish("e", 3).averageEnergy() == 0.0);

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}