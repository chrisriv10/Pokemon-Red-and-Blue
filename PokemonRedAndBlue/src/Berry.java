public class Berry {
    private int healAmount;
    public int berryCount;

    public Berry(){
        this.healAmount = 10;
    }
    public void useBerry(Pokemon target){
        int oldHealth = target.hp;
        oldHealth += healAmount;
        System.out.println(target.pokemonName + " has recovered 10 HP and now has " + target.hp + " HP!");
    }
    public void addBerry(){
        berryCount++;
    }

    public int getBerries(){
        return berryCount;
    }
}