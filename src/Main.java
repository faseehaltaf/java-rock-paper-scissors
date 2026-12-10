
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Player Name: ");
        String name = input.nextLine();
        String again;
        do {
            Player player = new Player(name);
            Game game = new Game(player);
            System.out.println("\nWelcome " + player.getName());
            System.out.println("Rock Paper Scissors Game!");
            for (int i = 1; i <= 3; i++) {
                System.out.println("\n===== ROUND " + i + " =====");
                boolean valid = false;
                while (!valid) {
                    System.out.print("Enter your choice (Rock/Paper/Scissors): ");
                    String choice = input.nextLine();
                    valid = game.play(choice);}}
            System.out.println("\n===== FINAL RESULT =====");
            System.out.println("Player Score: " + game.getPlayerScore());
            System.out.println("Computer Score: " + game.getComputerScore());
            if (game.getPlayerScore() > game.getComputerScore()) {
                System.out.println(name + " is the Winner!");}
            else if (game.getComputerScore() > game.getPlayerScore()) {
                System.out.println("Computer is the Winner!");}
            else {
                System.out.println("Match Draw!");}
            System.out.print("\nDo you want to play again? (yes/no): ");
            again = input.nextLine().trim().toLowerCase();
        } while (again.equals("yes"));
        System.out.println("\nThanks for Playing!");
        input.close();}}
