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

        Microbe b = new Microbe("Lava", "Tufelka", 100, 5.0);
        Microbe c = b.divide();
        check("Normal: divide splits energy and sets generation to 2", b.getEnergy() == 50 && c.getEnergy() == 50 && c.getGeneration() == 2 && c.getName().equals("Lava-g2"));


    }
}