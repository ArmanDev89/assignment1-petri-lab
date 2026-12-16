public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity){
        if(label == null || label.isBlank()){
            this.label = "dish";
        } else {
            this.label = label;
        }

        if(!(capacity >= 1 && capacity <= 100)){
            capacity = 10;
        }
        this.slots = new Microbe[capacity];
        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel(){
        return label;
    }

    public int getCount(){
        return count;
    }

    public int getTickNumber(){
        return tickNumber;
    }

    public int getCapacity(){
        return slots.length;
    }

    public boolean add(Microbe m){
        if(m == null || count == slots.length){
            return false;
        } else{
            slots[count] = m;
            count++;
        }
        return true;
    }

    public Microbe get(int index){
        if(index >= 0 && index < count){
            return slots[index];
        }
        return null;
    }

    public void feedAll(int portion){
        for(int i = 0; i < count; i++){
            slots[i].eat(portion);
        }
    }

    public int tick(){
        tickNumber++;
        int before = count;

        for(int i = 0; i < before; i++){
            slots[i].live();
        }

        int daughtersAdded = 0;
        for(int i = 0; i < before; i++){
            Microbe daughter = slots[i].divide();

            if(daughter != null){
                if(add(daughter)){
                    daughtersAdded++;
                }
            }
        }

        return daughtersAdded;
    }

    public int countAlive(){
        int res = 0;
        for(int i = 0; i < count; i++){
            if(slots[i].isAlive()){
                res++;
            }
        }
        return res;
    }

    public Microbe strongest(){
        Microbe strong = null;
        for(int i = 0; i < count; i++){
            if(slots[i].isAlive() && (strong == null || slots[i].getEnergy() > strong.getEnergy())){
                strong = slots[i];
            }
        }
        return strong;
    }

    public double averageEnergy(){
        double sum = 0;
        int alive = countAlive();
        for(int i = 0; i < count; i++){
            if(slots[i].isAlive()){
                sum += slots[i].getEnergy();
            }
        }
        if(alive == 0){
            return 0.0;
        }
        return sum/alive;
    }

    public int removeDead(){
        int removed = 0;
        int idx = 0;
        for(int i = 0; i < count; i++){
            if(slots[i].isAlive()){
                if(idx < i){
                    slots[idx] = slots[i];
                    slots[i] = null;
                }
                idx++;
            } else{
                slots[i] = null;
                removed++;
            }
        }
        count = idx;
        return removed;
    }

    public void printReport(){
        System.out.printf("%s tick %d | %d alive / %d in dish (capacity %d)%n", label, tickNumber, countAlive(), count, getCapacity());
        for(int i = 0; i < count; i++){
            System.out.println(slots[i].toString());
        }
    }

    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, avg energy %.1f", label, count, getCapacity(), countAlive(), averageEnergy());
    }
}