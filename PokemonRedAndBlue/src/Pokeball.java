public class Pokeball {
    public int ballCount;
    private final double catchChance;

    public Pokeball(int initialBalls){
        this.catchChance = 0.33;
        this.ballCount = initialBalls;
    }

    public boolean useBall(Pokemon target){
        double roll = Math.random();
        if (ballCount > 0 && catchChance > roll){
            System.out.println("You caught " + target.pokemonName + "!");
            ballCount--;
            return true;
        } else if (ballCount > 0 && catchChance < roll){
            System.out.println("You failed to catch " + target.pokemonName + "!");
            ballCount--;
            return false;
        } else {
            System.out.println("You're out of Pokeballs!");
            return false;
        }
    }
    public void addBall(int amount){
        ballCount+= amount;
        System.out.println("You now have " + amount + " Pokeballs.");
    }
    public int getBalls(){
        return ballCount;
    }
}