import java.util.ArrayList;
import java.util.Scanner;

public class Battle {
    public Battle(Pokemon selectedPokemon, Pokemon wildPokemon, Pokeball pokeballs, ArrayList<Pokemon> playerInventory, Potion potions, Berry berries) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Battle Start!");
        Thread.sleep(1000);
        System.out.println("Your " + selectedPokemon.pokemonName + " vs. " + wildPokemon.pokemonName + "!");
        Thread.sleep(1000);
        System.out.println("Your turn!");
        Thread.sleep(1000);
        boolean battleActive = true;

        while (battleActive) {
            System.out.println("Select an option.\n");
            Thread.sleep(500);
            System.out.println("1. Attack\n2. Heal\n3. Catch Pokemon\n4. Run\n");
            Thread.sleep(500);
            System.out.print("Enter your choice: ");
            String choice = scanner.next().toLowerCase();

            if (choice.equals("attack") || choice.equals("1")) {
                ArrayList<Attack> moves = selectedPokemon.getMoves();
                System.out.println("Select a move.");
                Thread.sleep(500);

                for (int i = 0; i < moves.size(); i++) {
                    System.out.println((i + 1) + ". " + moves.get(i));
                }

                int moveChoice = scanner.nextInt() - 1;

                if (moveChoice < 0 || moveChoice >= moves.size()) {
                    System.out.println("Invalid move selected.");
                    continue;
                }

                Attack chosenMove = moves.get(moveChoice);
                wildPokemon.hp -= chosenMove.power;
                System.out.println(selectedPokemon.pokemonName + " used " + chosenMove.name + "!");
                Thread.sleep(1000);

                if (wildPokemon.hp <= 0) {
                    System.out.println(wildPokemon.pokemonName + " fainted!");
                    Thread.sleep(1500);
                    System.out.println("You won the battle!\n");
                    battleActive = false;
                } else {
                    ArrayList<Attack> wildMoves = wildPokemon.getMoves();
                    Attack wildMove = wildMoves.get((int)(Math.random() * wildMoves.size()));
                    selectedPokemon.hp -= wildMove.power;
                    System.out.println(wildPokemon.pokemonName + " used " + wildMove.name + "!");
                    Thread.sleep(1000);

                    if (selectedPokemon.hp <= 0) {
                        System.out.println(selectedPokemon.pokemonName + " fainted!");
                        Thread.sleep(1000);
                        System.out.println("You lost the battle...\n");
                        battleActive = false;
                    }
                }

            } else if (choice.equals("heal") || choice.equals("2")) {
                System.out.println("1. Use Potion\n2. Use Berry\n");
                Thread.sleep(500);
                System.out.print("Enter option: ");
                int healChoice = scanner.nextInt();

                if (healChoice == 1) {
                    if (potions.getPotion() > 0) {
                        potions.usePotion(selectedPokemon);
                    } else {
                        System.out.println("You're out of potions!");
                        Thread.sleep(500);
                    }
                } else if (healChoice == 2) {
                    if (berries.getBerries() > 0) {
                        berries.useBerry(selectedPokemon);
                    } else {
                        System.out.println("You're out of berries!");
                        Thread.sleep(500);
                    }
                }

                if (wildPokemon.hp > 0) {
                    ArrayList<Attack> wildMoves = wildPokemon.getMoves();
                    Attack wildMove = wildMoves.get((int)(Math.random() * wildMoves.size()));
                    selectedPokemon.hp -= wildMove.power;
                    System.out.println(wildPokemon.pokemonName + " used " + wildMove.name + "!");
                    Thread.sleep(1000);

                    if (selectedPokemon.hp <= 0) {
                        System.out.println(selectedPokemon.pokemonName + " fainted!");
                        Thread.sleep(1000);
                        System.out.println("You lost the battle...\n");
                        Thread.sleep(500);
                        battleActive = false;
                    }
                }

            } else if (choice.equals("run") || choice.equals("4")) {
                System.out.println("You ran away!\n");
                Thread.sleep(500);
                battleActive = false;

            } else if (choice.equals("catch pokemon") || choice.equals("3")) {
                if (pokeballs.useBall(wildPokemon)) {
                    playerInventory.add(wildPokemon);
                    battleActive = false;
                } else {
                    if (wildPokemon.hp > 0) {
                        ArrayList<Attack> wildMoves = wildPokemon.getMoves();
                        Attack wildMove = wildMoves.get((int)(Math.random() * wildMoves.size()));
                        selectedPokemon.hp -= wildMove.power;
                        System.out.println(wildPokemon.pokemonName + " used " + wildMove.name + "!");
                        Thread.sleep(1000);

                        if (selectedPokemon.hp <= 0) {
                            System.out.println(selectedPokemon.pokemonName + " fainted!");
                            Thread.sleep(1000);
                            System.out.println("You lost the battle...\n");
                            Thread.sleep(500);
                            battleActive = false;
                        }
                    }
                }

            } else {
                System.out.println("You didn't do anything!");
                Thread.sleep(500);
                if (wildPokemon.hp > 0) {
                    ArrayList<Attack> wildMoves = wildPokemon.getMoves();
                    Attack wildMove = wildMoves.get((int)(Math.random() * wildMoves.size()));
                    selectedPokemon.hp -= wildMove.power;
                    System.out.println(wildPokemon.pokemonName + " used " + wildMove.name + "!");
                    Thread.sleep(1000);

                    if (selectedPokemon.hp <= 0) {
                        System.out.println(selectedPokemon.pokemonName + " fainted!");
                        Thread.sleep(1000);
                        System.out.println("You lost the battle...\n");
                        Thread.sleep(500);
                        battleActive = false;
                    }
                }
            }
        }
    }
}
