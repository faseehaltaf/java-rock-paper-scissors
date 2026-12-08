import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Player Name: ");
        String name = input.nextLine();

        Player player = new Player(name);

        Game game = new Game(player);

        System.out.println("\nWelcome " + player.getName());
        System.out.println("Rock Paper Scissors Game!");

        System.out.print("Enter your choice (Rock/Paper/Scissors): ");
        String choice = input.nextLine();

        game.play(choice);

        input.close();
    }
}