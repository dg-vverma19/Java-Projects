import java.util.Random;
import java.util.Scanner;

public class Dumb {
    public static void main(String[] args) {
        // chatgpt list
        String[] words = {
            // Nouns
            "Success", "Journey", "Dream", "Hope", "Fear", "Courage", "Strength", "Passion", 
            "Wisdom", "Happiness", "Vision", "Change", "Purpose", "Challenge", "Destiny", 
            "Light", "Future", "Path", "Love", "Power", "Inspiration", "Effort", "Mindset", 
            "Breakthrough", "Opportunity", "Potential", "Determination", "Leadership", "Achievement", 
            "Discipline", "Grit", "Energy", "Faith", "Confidence", "Character", "Ambition", 
            "Resilience", "Hustle", "Willpower", "Commitment", "Success", "Progress", "Balance",

            // Verbs
            "Believe", "Achieve", "Inspire", "Conquer", "Rise", "Shine", "Overcome", "Thrive", 
            "Transform", "Embrace", "Grow", "Chase", "Lead", "Persist", "Create", "Elevate", 
            "Endure", "Dream", "Focus", "Win", "Strive", "Push", "Challenge", "Adapt", "Fail", 
            "Succeed", "Imagine", "Build", "Empower", "Break", "Trust", "Learn", "Evolve", 
            "Fight", "Explore", "Move", "Change", "Develop", "Advance", "Act", "Decide",

            // Adjectives/Adverbs
            "Strong", "Fearless", "Brave", "Limitless", "Bold", "Relentless", "Resilient", 
            "Unstoppable", "Positive", "Courageous", "Infinite", "Radiant", "Determined", 
            "Passionate", "Focused", "Grateful", "Confident", "Dedicated", "Driven", "Energetic", 
            "Relentless", "Hopeful", "Daring", "Vibrant", "Dynamic", "Unshakable", "Fearless", 
            "Powerful", "Unbreakable", "Invincible", "Optimistic", "Persistent", "Steadfast", 
            "Faithful", "Ambitious", "Hardworking", "Resourceful", "Tough", "Patient", "Brilliant", "Wise"
        };

        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        clearConsole();
        System.out.print("Would you like to hear an inspirational Quote: ");
        String yes = scanner.nextLine();
        String quote = randQuote(words, rand) + "!";
        clearConsole();

        if (yes.equalsIgnoreCase("yes")) {
            System.out.println("Good Boy.");
        } 
        else {
            System.out.println("Womp Womp");
        }
        System.out.println();
        delay(650);
        System.out.println(quote);    
        delay(3000);
        clearConsole();
        
        scanner.close();
    }

    public static String randQuote(String[] words, Random rand) {
        String word = "";
        int randLength = rand.nextInt(5,16);

        for (int i = 0; i < randLength; i++) {
            int randNum = rand.nextInt(words.length);
            word += words[randNum] + " ";
        }

        return word; 
    }

    public static void clearConsole() {
        try {
            String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {

        }
    }

    public static void delay(int ms) {
        try {
            Thread.sleep(ms); // thread to add 200ms animation effect
        } catch (Exception e) {
            // if exception is thrown for Threads, keep going with the code
        }
    }

}