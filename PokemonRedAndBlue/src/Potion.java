public class Potion {
    private int healAmount;
    public int potionCount;

    public Potion(){
        this.healAmount = 20;
    }

    public void usePotion(Pokemon target){
        potionCount--;
        int oldHP = target.hp;
        target.hp += healAmount;
        System.out.println(target.pokemonName + " has recovered 20 HP and now has " + target.hp + " HP!");
    }

    public void addPotion(){
        potionCount++;
    }

    public int getPotion(){
        return potionCount;
    }
}