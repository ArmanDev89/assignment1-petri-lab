public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }
    public static void main(String[] args){
        Microbe a = new Microbe("Savelii", "Tufelka", 100, 5.0);
        check("Normal: metabolism removes energy by scale * 3 to ceiling units", a.metabolism() == 15);

        PetriDish dish = new PetriDish("new", 3);
        dish.add(a);
        dish.add(new Microbe("Savelii", "Tufelka", 6, 3.0));
        int newMicrobes = dish.tick();
        check("Normal: dish increments tickNumber, divides microbes with sufficient energy and kills microbes with no energy", dish.getTickNumber() == 1 && newMicrobes == 1 && dish.getCount() == 3 && dish.countAlive() == 2);

        int removed = dish.removeDead();
        check("Normal: removeDead deletes all dead microbes and moves alive ones to the left without changing the order", removed == 1 && dish.getCount() == 2 && dish.get(0).getName().equals("Savelii") && dish.get(1).getName().equals("Savelii-g2") && dish.get(2) == null);

        Microbe b = new Microbe("Lava", "Tufelka", 100, 5.0);
        Microbe c = b.divide();
        check("Normal: divide splits energy and sets generation to 2", b.getEnergy() == 50 && c.getEnergy() == 50 && c.getGeneration() == 2 && c.getName().equals("Lava-g2"));

        Microbe div = new Microbe("A", "s", 80, 0.5);
        check("Boundary: 80 energy can divide and 0.5 size is valid", div.canDivide() && div.getSize() == 0.5);

        div.eat(25);
        check("Boundary: eat doesn't increase energy more than 100", div.getEnergy() == 100);

        Microbe zero = new Microbe("A", "s", 0, 10.0);
        check("Boundary: 0 energy microbe is alive and energy with size are valid", zero.isAlive() && zero.getEnergy() == 0 && zero.getSize() == 10.0);

        Microbe invalid = new Microbe("", null, -1, 200);
        check("Invalid: name is replaced with microbe, null specie replaced with unknown, invalid energy is at 50 and invalid size is at 1.0", invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown") && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);

        check("Invalid: setSize rejects values out of range", !invalid.setSize(0.1) && !invalid.setSize(15.0) && invalid.getSize() == 1.0);

        check("Invalid: setName rejects null and blank names", !invalid.setName(" ") && !invalid.setName(null) && invalid.getName().equals("microbe"));

        System.out.println();
        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}