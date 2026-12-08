import java.util.Random;

public class Game {

    private Player player;
    private int playerScore = 0;
    private int computerScore = 0;

    public Game(Player player) {
        this.player = player;
    }

    public void play(String playerChoice) {

        playerChoice = normalize(playerChoice);
        if (playerChoice == null) {
            System.out.println("Invalid choice! Please enter Rock, Paper or Scissors.");
            return;
        }

        player.setChoice(playerChoice);

        String[] choices = {"Rock", "Paper", "Scissors"};

        Random random = new Random();

        String computerChoice = choices[random.nextInt(3)];

        System.out.println("\nPlayer: " + player.getChoice());
        System.out.println("Computer: " + computerChoice);

        if (playerChoice.equals(computerChoice)) {
            System.out.println("It's a Draw");
        }
        else if (
                (playerChoice.equals("Rock") && computerChoice.equals("Scissors")) ||
                        (playerChoice.equals("Paper") && computerChoice.equals("Rock")) ||
                        (playerChoice.equals("Scissors") && computerChoice.equals("Paper"))
        ) {
            System.out.println("You Win!");
            playerScore++;
        }
        else {
            System.out.println("Computer Wins!");
            computerScore++;
        }

        System.out.println("Player Score: " + playerScore);
        System.out.println("Computer Score: " + computerScore);
    }

    // Accepts any letter case and extra spaces, e.g. "paper", " ROCK ", "sCiSsOrS"
    private String normalize(String input) {
        if (input == null) {
            return null;
        }
        String value = input.trim().toLowerCase();
        switch (value) {
            case "rock":
                return "Rock";
            case "paper":
                return "Paper";
            case "scissors":
                return "Scissors";
            default:
                return null;
        }
    }
}
