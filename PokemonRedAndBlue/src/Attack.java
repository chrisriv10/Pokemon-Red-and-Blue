public class Attack {
    String name;
    int power;

    public Attack(String name, int power){
        this.name = name;
        this.power = power;
    }

    @Override
    public String toString() {
        return name + " (Power: " + power + ")";
 }
}