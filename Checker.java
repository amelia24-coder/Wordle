import java.util.*;
public class Checker {

    private String target;
    private ArrayList<String> validWords;
    private static final int MAX_LENGTH = 5;
    private static final int GREEN = 1;
    private static final int YELLOW = 0;
    private static final int GREY = -1;
    
    public Checker(String target, ArrayList<String> validWords) {
        this.target = target;
        this.validWords = validWords;
    }

    public int[] check(String guess) {
        if (this.validWords.size() == 0) {
            System.out.println("Error loading words file.");
        }
        if (this.validWords.contains(guess) && guess.length() == MAX_LENGTH) {
            //valid word: now compare to target

            int[] res = compare(guess);
            return res;
        }
        
        //invalid word: return empty array
        return new int[0];
        
    }

    public int[] compare(String guess) {
        int[] used = new int[26];
        for (int i = 0; i < MAX_LENGTH; i++) {
            used[target.charAt(i) - 'a']++;
        }

        if (this.target.equals(guess)) {
            int[] res = {GREEN, GREEN, GREEN, GREEN, GREEN};
            return res;
        }
        else {
            int[] res = {GREY, GREY, GREY, GREY, GREY};
            for (int i = 0; i < MAX_LENGTH; i++) {
                //look for greens
                if (guess.charAt(i) == this.target.charAt(i)) {
                    res[i] = GREEN;
                    used[guess.charAt(i) - 'a']--;
                }
            }

            //look for yellows
            for (int i = 0; i < MAX_LENGTH; i++) {
                if (res[i] == GREY && used[guess.charAt(i) - 'a'] > 0) {
                    res[i] = YELLOW;
                    used[guess.charAt(i) - 'a']--;
                    //make yellow
                }
            }
            return res;
    }

    //used to check if the word is correct, provide feedback
}
}