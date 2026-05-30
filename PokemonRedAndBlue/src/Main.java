import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        String trainerName = "";
        int money = 50;
        Pokeball ballCount = new Pokeball(3);
        Potion potions = new Potion();
        Berry berries = new Berry();
        Pokemon starterPokemon = null;
        ArrayList<Pokemon> playerInventory = new ArrayList<>();

        Pokemon squirtle = new Pokemon("Squirtle", 45, 50, 65);
        squirtle.addMove(new Attack("Tackle", 15));
        squirtle.addMove(new Attack("Water Gun", 20));
        Pokemon bulbasaur = new Pokemon("Bulbasaur", 45, 50, 50);
        bulbasaur.addMove(new Attack("Tackle", 10));
        bulbasaur.addMove(new Attack("Vine Whip", 15));
        Pokemon charmander = new Pokemon("Charmander", 40, 50, 45);
        charmander.addMove(new Attack("Scratch", 10));
        charmander.addMove(new Attack("Ember", 18));
        Pokemon onix = new Pokemon("Onix", 90, 100, 120);
        onix.addMove(new Attack("Rock Throw", 20));
        onix.addMove(new Attack("Tackle", 15));
        onix.addMove(new Attack("Bind", 10));
        onix.addMove(new Attack("Iron Tail", 25));

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Pokemon Red and Blue!");
        Thread.sleep(1500);
        System.out.println("What is your name?\n");
        Thread.sleep(500);
        System.out.print("Enter your name: ");
        trainerName = scanner.nextLine();
        Thread.sleep(1000);

        while (starterPokemon == null) {
            System.out.println("\nSelect your Pokemon, " + trainerName + ".\n");
            Thread.sleep(1000);
            System.out.println("1. Bulbasaur\n2. Charmander\n3. Squirtle\n");
            System.out.print("Enter your choice: ");
            String choice = scanner.next().toLowerCase();

            if (choice.equals("bulbasaur") || choice.equals("1")) {
                starterPokemon = bulbasaur;
            } else if (choice.equals("charmander") || choice.equals("2")) {
                starterPokemon = charmander;
            } else if (choice.equals("squirtle") || choice.equals("3")) {
                starterPokemon = squirtle;
            } else {
                System.out.println("Please select a Pokemon.\n");
            }
        }

        System.out.println("");
        System.out.println("\nYou have selected " + starterPokemon + "!\n");
        Thread.sleep(1000);
        playerInventory.add(starterPokemon);
        Pokemon selectedPokemon = starterPokemon;
        boolean running = true;

        while (running) {
            System.out.println("\nSelect an option.\n\n1. Explore the wild\n2. Train your Pokemon\n3. Manage Pokemon\n4. Visit Poke Mart\n5. Visit Poke Center\n6. Challenge Pokemon Gym Leader\n7. Exit the game\n");
            Thread.sleep(500);
            System.out.print("Enter your choice: ");
            Thread.sleep(500);
            int gameChoice = scanner.nextInt();
            scanner.nextLine();

            switch (gameChoice) {
                case 1:
                    Random random = new Random();
                    int event = random.nextInt(101);
                    System.out.println("You explore the wilderness.");
                    Thread.sleep(750);

                    if (event == 100) {
                        System.out.println("A mythical Pokemon has appeared!");
                        Thread.sleep(2000);
                        Pokemon mew = new Pokemon("Mew", 150, 100, 100);
                        mew.addMove(new Attack("Psystrike", 40));
                        mew.addMove(new Attack("Aura Sphere", 35));
                        mew.addMove(new Attack("Metronome", 50));
                        Pokemon[] mythicPokemonList = { mew };
                        Pokemon wild = mythicPokemonList[random.nextInt(mythicPokemonList.length)];
                        new Battle(selectedPokemon, wild, ballCount, playerInventory, potions, berries);
                    } else if (event <= 99 && event > 50) {
                        System.out.println("A wild Pokemon has appeared!");
                        Thread.sleep(1000);
                        Pokemon pidgey = new Pokemon("Pidgey", 30, 20, 15);
                        pidgey.addMove(new Attack("Gust", 12));
                        Pokemon rattata = new Pokemon("Rattata", 25, 25, 10);
                        rattata.addMove(new Attack("Quick Attack", 10));
                        Pokemon caterpie = new Pokemon("Caterpie", 20, 10, 5);
                        caterpie.addMove(new Attack("String Shot", 5));
                        Pokemon weedle = new Pokemon("Weedle", 22, 12, 7);
                        weedle.addMove(new Attack("Poison Sting", 6));
                        Pokemon[] wildPokemonList = { pidgey, rattata, caterpie, weedle };
                        Pokemon wild = wildPokemonList[random.nextInt(wildPokemonList.length)];
                        new Battle(selectedPokemon, wild, ballCount, playerInventory, potions, berries);
                    } else if (event < 50 && event > 25) {
                        System.out.println("Nothing eventful happened.");
                        Thread.sleep(500);
                    } else if (event < 25 && event > 12) {
                        System.out.println("You found a berry!");
                        Thread.sleep(1000);
                        berries.addBerry();
                    } else if (event < 12 && event > 5) {
                        System.out.println("You found a PokeBall!");
                        Thread.sleep(1000);
                        ballCount.addBall(1);
                    } else {
                        System.out.println("You found a potion!");
                        Thread.sleep(1000);
                        potions.addPotion();
                    }
                    break;
                case 2:
                    System.out.println("You decide to train " + selectedPokemon.pokemonName + "!\n");
                    Thread.sleep(1000);
                    Train train = new Train();
                    train.trainPokemon(selectedPokemon);
                    break;
                case 3:
                    System.out.println("Your Pokemon:");
                    Thread.sleep(500);
                    for (int i = 0; i < playerInventory.size(); i++) {
                        Pokemon p = playerInventory.get(i);
                        System.out.println((i + 1) + ". " + p.pokemonName + " - HP: " + p.hp + " | ATK: " + p.attack + " | DEF: " + p.defense);
                    }
                    Thread.sleep(500);

                    System.out.println("\nEnter the number of the Pokemon to select it as your active Pokemon, or 0 to return:");
                    int selected = scanner.nextInt();
                    scanner.nextLine();
                    if (selected > 0 && selected <= playerInventory.size()) {
                        selectedPokemon = playerInventory.get(selected - 1);
                        Thread.sleep(500);
                        System.out.println(selectedPokemon.pokemonName + " is now your active Pokemon!");
                    } else if (selected == 0) {
                        System.out.println("Returning to main menu...");
                        Thread.sleep(500);
                    } else {
                        System.out.println("Invalid choice.");
                    }
                    break;
                case 4:
                    System.out.println("You make your way to the nearest Poke Mart.");
                    Thread.sleep(500);
                    System.out.println("Items for sale:\n");
                    Thread.sleep(500);
                    System.out.println("1. Potion - 10 dollars");
                    System.out.println("2. Pokeball - 5 dollars\n");
                    Thread.sleep(500);
                    System.out.print("Enter your choice: ");
                    String storeChoice = scanner.next().toLowerCase();
                    scanner.nextLine();

                    if (storeChoice.equals("1") || storeChoice.equals("potion")) {
                        if (money >= 10) {
                            System.out.println("You purchased a potion.");
                            money -= 10;
                            potions.addPotion();
                            Thread.sleep(500);
                        } else {
                            System.out.println("You don't have enough money!");
                            Thread.sleep(500);
                        }
                    } else if (storeChoice.equals("2") || storeChoice.equals("pokeball")) {
                        if (money >= 5) {
                            System.out.println("You purchased a Pokeball.");
                            money -= 5;
                            ballCount.addBall(1);
                            Thread.sleep(500);
                        } else {
                            System.out.println("You don't have enough money!");
                            Thread.sleep(500);
                        }
                    }
                    break;
                case 5:
                    System.out.println("You make your way to the nearest Poke Center.\n");
                    Thread.sleep(500);
                    System.out.println("Nurse Joy: Welcome! Would you like to heal your Pokemon?\n");
                    Thread.sleep(500);
                    System.out.println("1. Yes\n2. No\n");
                    System.out.print("Enter your choice: ");
                    String centerChoice = scanner.next().toLowerCase();

                    if (centerChoice.equals("1") || centerChoice.equals("yes")) {
                        for (Pokemon playerPokemon : playerInventory) {
                            playerPokemon.healToFull();
                        }
                        System.out.println("All of your Pokemon recovered to full HP!\n");
                        Thread.sleep(1000);
                        System.out.println("Nurse Joy: Thank you for visiting Poke Center! We hope to see you again soon.\n");
                        Thread.sleep(1000);
                    } else if (centerChoice.equals("2") || centerChoice.equals("no")) {
                        System.out.println("Nurse Joy: Thank you for visiting Poke Center! We hope to see you again soon.\n");
                        Thread.sleep(500);
                    }
                    break;
                case 6:
                    System.out.println("You enter Pewter City Gym and are greeted by the Gym Leader");
                    Thread.sleep(500);
                    System.out.println("Brock: Welcome, Trainer! I'm Brock. Let's battle!");
                    Thread.sleep(1000);
                    System.out.println("Gym Leader Brock challenged you!");
                    Thread.sleep(2000);
                    Pokemon gymOnix = new Pokemon("Onix", 90, 100, 120);
                    gymOnix.addMove(new Attack("Rock Throw", 20));
                    gymOnix.addMove(new Attack("Tackle", 15));
                    gymOnix.addMove(new Attack("Bind", 10));
                    gymOnix.addMove(new Attack("Iron Tail", 25));
                    new Battle(selectedPokemon, gymOnix, ballCount, playerInventory, potions, berries);

                    if (gymOnix.hp <= 0) {
                        System.out.println("Brock: Woah! You beat me!");
                        Thread.sleep(1000);
                        System.out.println("Brock: Here's your reward!");
                        Thread.sleep(2000);
                        System.out.println("You received 50 dollars and an Onix!");
                        money += 50;
                        playerInventory.add(onix);
                    } else {
                        System.out.println("Looks like I won. Better luck next time, " + trainerName + "!");
                        Thread.sleep(500);
                        System.out.println("You exit Pewter City Gym.");
                        Thread.sleep(500);
                    }
                    break;
                case 7:
                    System.out.println("Are you sure you want to exit?\n");
                    Thread.sleep(500);
                    System.out.println("1. Yes\n2. No\n");
                    System.out.print("Select an option: ");
                    String gameExitChoice = scanner.next().toLowerCase();

                    if (gameExitChoice.equals("yes") || gameExitChoice.equals("1")) {
                        System.out.println("Thank you for playing Pokemon Red and Blue.\n");
                        Thread.sleep(1000);
                        System.out.println("Exiting game...");
                        running = false;
                    } else if (gameExitChoice.equals("no") || gameExitChoice.equals("2")) {
                        // Do nothing
                    } else {
                        System.out.println("Please select a valid option.");
                        Thread.sleep(500);
                    }
                    break;
                default:
                    System.out.println("Please select a valid option.");
                    Thread.sleep(500);
            }
        }
    }
}
