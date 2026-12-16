public class Main {
    public static void main(String[] args){
        PetriDish dish = new PetriDish("", 10);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid microbe: " + invalid);

        dish.add(invalid);

        dish.add(new Microbe("Arman", "E.coli", 100, 0.5));
        dish.add(new Microbe("Bekzat", "E.coli", 55, 1.0));
        dish.add(new Microbe("Amir", "Human", 30, 2.3));
        dish.add(new Microbe("Savelii", "Human", 80, 0.9));
        dish.add(new Microbe("Iska", "Monke", 77, 5.6));

        dish.printReport();
        System.out.println();

        for(int i = 1; i <= 8; i++){
            if(i == 2){
                dish.feedAll(15);
            }

            int newMicrobes = dish.tick();
            System.out.println("tick: " + i + " new microbes: " + newMicrobes);
            dish.printReport();

            if(i == 7){
                int removed = dish.removeDead();
                System.out.println("Removed microbes: " + removed);
            }
            System.out.println();
        }
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}