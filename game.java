import java.util.Scanner;
import java.util.Arrays;

public class game {
    public static void main(String[] args) {
        final int MAX_LENGTH = 5;
        final int MAX_GUESS = 6;
        final int GREEN = 1;
        final int YELLOW = 0;
        final int GREY = -1;
        final int[] WIN = {GREEN, GREEN, GREEN, GREEN, GREEN};
        final String ANSI_GREY = "\u001B[0m";
        final String ANSI_YELLOW = "\u001B[33m";
        final String ANSI_GREEN = "\u001B[32m";

        //main game loop: handles inputs and outputs
        System.out.println("Welcome to wordle! Guess a 5 letter word to begin!");
        Loader loader = new Loader();
        String target = loader.chooseTarget();
        //System.out.println("TARGET" + target);

        Checker checker = new Checker(target, loader.getValidWords());
        Scanner sc = new Scanner(System.in);
        int attempt = MAX_GUESS;
        while (attempt > 0) {
            String guess = sc.nextLine();
            int[] res = checker.check(guess);
            if (res.length > 0) {
                if (Arrays.equals(res, WIN)) {
                    System.out.println(ANSI_GREEN + "WIN: "+ target + ANSI_GREY);
                    attempt = 0;
                }
                else {
                    for (int j = 0; j < MAX_LENGTH; j++) {
                        int output = res[j];
                        switch(output) {
                            case GREEN:
                                System.out.print(ANSI_GREEN + guess.charAt(j) + ANSI_GREY);
                                break;
                            case YELLOW:
                                System.out.print(ANSI_YELLOW + guess.charAt(j) + ANSI_GREY);
                                break;
                            case GREY:
                                System.out.print(guess.charAt(j));
                                break;
                        }
                    }
                    attempt--;
                    if (attempt == 0) {
                        System.out.println("\nGame over! The word was " + target);
                    }
                    else {
                        System.out.println("\nGuess again: " + attempt + " guesses remaining");
                    }
                }
                
            }
            else {
                System.out.println("Invalid word: try again.");
                //loop again!
            }
        }
            
    }
}
