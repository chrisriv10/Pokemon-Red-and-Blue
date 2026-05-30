public class Train {
    double trainChance = 0.25;
    int increaseAmount;

    public Train(){
        this.increaseAmount = 3;
    }

    public void trainPokemon(Pokemon selectedPokemon) throws Exception {
        double roll = Math.random();

        if (trainChance > roll){
            System.out.println("Your " + selectedPokemon.pokemonName + " increased its stats!\n");
            Thread.sleep(1000);
            selectedPokemon.hp += increaseAmount;
            selectedPokemon.attack += increaseAmount;
            selectedPokemon.defense += increaseAmount;
            System.out.println(selectedPokemon.pokemonName + " new stats: \n" + " HP: " + selectedPokemon.hp + "\n ATK: " + selectedPokemon.attack + "\n DEF: " + selectedPokemon.defense);

        } else {
            System.out.println("Training had no effect.");
            Thread.sleep(500);
        }
    }
}