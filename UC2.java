import java.util.Random;

public class UC2 {

    public static void main(String[] args) {

        Random random = new Random();

        // Game state variables
        char userSymbol;
        char computerSymbol;
        String currentPlayer;

        // Toss (0 or 1)
        int toss = random.nextInt(2);

        if (toss == 0) {
            currentPlayer = "User";
            userSymbol = 'X';
            computerSymbol = 'O';
        } else {
            currentPlayer = "Computer";
            userSymbol = 'O';
            computerSymbol = 'X';
        }

        // Display results
        System.out.println("Toss Result:");
        System.out.println("First Player: " + currentPlayer);
        System.out.println("User Symbol: " + userSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }
}
