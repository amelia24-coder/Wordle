import java.util.*;
import java.io.*;
public class Loader {

    ArrayList<String> validWords = new ArrayList<>();
    
    public Loader() {
        this.validWords = load();
    }

    public ArrayList<String> load() {
        try (BufferedReader br = new BufferedReader(new FileReader("validWords.txt"))) {
            String word;
            while ((word = br.readLine()) != null) {
                this.validWords.add(word);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }

        return this.validWords;
    }

    public String chooseTarget() {
        int randomNum = (int)(Math.random() * this.validWords.size());
        return this.validWords.get(randomNum);
    }

    public ArrayList<String> getValidWords() {
        return this.validWords;
    }
}