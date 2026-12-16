 /* PLAN */
        // Variables:
            // ArrayList of underscores (length of word)
            // ArrayList of wrong letters guessed
            // String of the word to guess
            // integer of number of wrong guesses, intialize at 0, limit is 6
            // char of the letter guessed -> create try catch for user input
            // Scanner for user input
        
        // Methods:
            // welcomeMessage -> display welcome message
            // main -> main method 
                // prompt user for to guess a letter or word
            // randWord(listOfWords?) -> randomly select a word from the list of words
            // fillUnderscores(ArrayList word) -> fill the arrayList with underscores, length of word
            // checkLetter(ArrayList word, Char letter) -> check if letter is in the word, if it is, return true, if not - return false
                // in main method, use word.charAt(i) to find where the letter is in the word, and set that value in the arrayList to the letter guessed
                // if letter is wrong, numOfWrongGuesses +1, add letter to arrayList of wrong letters guessed, and call hangman method
            // hangman(numOfWrongGuesses) -> this method will contain a switch case where the numOfWrongGuesses will determine how much of the person is drawn - 6 scenarios
            // checkWord(ArrayList word, String userWord) -> check if the word is correct, if it is, return true, if not - return false
                // in main method, if checkWord is false, add to numOfWrongGuesses +1, add word to arrayList of wrong letters guessed, and call hangman method
                // if word is correct, display message and end game
            // displayWord(ArrayList word) -> display the word with underscores and letters guessed
            // displayWrongLetters(ArrayList wrongLetters) -> display the wrong letters guessed
            // endGame() -> display goodbye message and end program
    /* PLAN */

public class HangMan {
    public static void main(String[] args) {


        clearConsole();
        System.out.println("Welcome to Hangman!");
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
    


   
}
