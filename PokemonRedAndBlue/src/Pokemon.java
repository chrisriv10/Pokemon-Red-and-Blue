 import java.util.ArrayList;
 
 class Pokemon {
    int hp;
    int maxHP;
    String pokemonName;
    int attack;
    int defense;
    ArrayList<Attack> moves;

    @Override
        public String toString() {
        return pokemonName; 
        }
    public Pokemon(String pokemonName, int hp, int attack, int defense){
        this.pokemonName = pokemonName;
        this.hp = hp;
        this.maxHP = hp;
        this.attack = attack;
        this.defense = defense;
        this.moves = new ArrayList<>();
    }
    public void addMove(Attack move){
        moves.add(move);
    }
    public ArrayList<Attack> getMoves(){
        return moves;
    }
    public void healToFull(){
        this.hp = this.maxHP;
    }
 }