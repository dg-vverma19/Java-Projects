// Programmed in Visual Studio Code

// imports
import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;

public class SlotMachine {

    public static final String[] SYMBOLS = {"a", "b", "c", "d", "e"}; // creating static final for symbols in slot machine
    public static final int NUM_OF_SPINS = 10; // Do animation 10 times
    public static final int DELAY_SPIN = 200; // 200 ms delay for animation
   
    public static void main(String[] args) {
        // set variables
        String[] slots = new String[3];
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        int totalMoney = 20;
        int betAmount = 0;
       
        // print intro
        clearConsole();
        String gameStart = intro(input).trim();

        // check if user wants to play, and if they want to play, start the game
        // if user does not type in spin or stop, print out error message
        while (!gameStart.equalsIgnoreCase("spin") && !gameStart.equalsIgnoreCase("stop")) {
            System.out.print("Please type in 'spin', or 'stop' to not play! ");
            gameStart = input.nextLine();
        }

        // if user types in spin, start the game
        while (!gameStart.equals("stop")) {
            clearConsole();

            // get slots, and print out the slots with animation
            betAmount = findBet(input, totalMoney);
            animation(slots, rand);
           
            clearConsole(); // clear console for readability 
            System.out.println("Final slot: " + Arrays.toString(slots));
            System.out.println();

            // find repeats, find profit, calculate total money
            int numOfrepeats = findRepeats(slots);
            int profit = calculateBet(numOfrepeats, betAmount);
            totalMoney = calculateTotal(profit, totalMoney, betAmount);

            // print out slot messages
            if (numOfrepeats == 2) {
                System.out.println("Congratulations! You have doubled your money! ");
            } else if (numOfrepeats == 3) {
                System.out.println("Wow! Three in a row! You have tripled your money! ");
            } else {
                System.out.println("Sorry, you have lost your bet money...");
            }
            System.out.println("Total: " + totalMoney);

            // if user has no money left, print out message and exit program
            if (totalMoney == 0) {
                System.out.println("Oh no! You are bankrupt! ");
                System.out.println("Sorry but I'm afraid you can't gamble anymore! ");
                System.exit(0); // exit program
            }
                       
            // prompt user if they want to play again
            System.out.println();
            System.out.print("Spin again? Type spin or stop! ");
            gameStart = (input.nextLine()).trim().toLowerCase(); // remove extra spaces, and be case insenstitive
           
            // print out error message again if user does not type in spin or stop
            while (!gameStart.equalsIgnoreCase("spin") && !gameStart.equalsIgnoreCase("stop")) {
                System.out.print("Please type in 'spin', or 'stop' to not play! ");
                gameStart = input.nextLine();
            }
        }
   
        // if user enters stop, program should stop
        if (gameStart.equals("stop")) {
            // stop program
            System.exit(0);
        }      
    }

    // void method {String[] symbols}
    // -> will print out welcome message, and how to play the game
    public static String intro(Scanner input) {
        // printing out welcome message
        System.out.println("Welcome to the slot machine game! ");
        System.out.println("********************************************************");
        System.out.print("Here are your symbols for this machine:  ");

        // printing out the symbols for this slot machine
        System.out.println(Arrays.toString(SYMBOLS));
        System.out.println("********************************************************");

        // print how to play
        System.out.println("**How to play** ");
        System.out.println("- Start with 20 dollars.  ");
        System.out.println("- Type 'spin,' to begin the slot machine. ");
        System.out.println("- The symbols will spin into random locations...   ");
        System.out.println("********************************************************");
        System.out.println("- Symbol displays twice --> bet money will double,");
        System.out.println("  and will be added to your total money. ");
        System.out.println("- Symbol is present all three times --> bet money triples,");
        System.out.println("  and will be added to your total money. ");
        System.out.println("********************************************************");
        System.out.println("- No repeats --> bet amount will lost! ");
        System.out.println("********************************************************");

        // Asking user if they want to play
        System.out.print("Would you like to start? Type spin to begin, or stop to stop! ");
        return input.nextLine();
    }

    // getSlot {String[] slots}
    // -> will find random index in SYMBOLS, and place that element in String[] slots
    public static String[] getSlot(String[] slots, Random rand) {
        // randomize symbols in array
        for (int i = 0; i < slots.length; i++) {
            // setting variable equal to a random index in the symbols array
            int randIndex = rand.nextInt(SYMBOLS.length);
            slots[i] = SYMBOLS[randIndex];
        }
        return slots;
    }

    // ask user for bet amount
    // was having scanner issues, chatgpt helped debug this
       // forgot to clear input buffer after nextInt(), chatgpt helped me find this
    public static int findBet(Scanner input, int total) {
        int betAmount = 0; // creating new local variable for bet amount
   
        // prompting the user if they want to play
        System.out.print("How much would you like to bet? - type 'all in' to bet everything! Total:  " + total + "   ");

        // check if user entered integer
        while (!input.hasNextInt()) {
            // even if user does not put all in, this still calls our scanner
            String allIn = input.nextLine().trim(); // read full line

            // if user types in 'all in', bet everything
            if (allIn.equalsIgnoreCase("all in") || allIn.equalsIgnoreCase("allin")) {
                return total;
            }
            System.out.print("Invalid Input, please try again: ");      
        }
       
        betAmount = input.nextInt(); // now we can keep the integer value in our betAmount
        input.nextLine(); // clears the extra enter - chatgpt helped me find this
       
        // bet amount cannot be greater than total amount, nor less than 0
        while (betAmount > total || betAmount <= 0) {
            if (betAmount > total) {
                System.out.print("Bet amount cannot be higher than total! Try again: ");
            } else {
                System.out.print("Bet amount must be greater than 0! Try again: ");
            }
           
            // Repeat from before, check if user input is integer
            while (!input.hasNextInt()) {
                System.out.print("Invalid Input, please enter a number: ");
                input.next(); // consume the invalid input // clear the input buffer
            }
           
            betAmount = input.nextInt();
            input.nextLine(); // clears the extra enter 
        }
        return betAmount;
    }
 
    // findRepeats {String[]]} -> finds repeats in slots array, given that slots is a String[] of length 3
    // will check if a symbol is repeated twice or three times, and return 2 or 3 respectively
    // increment numOfTimes each time a symbol is shown again in the list
    public static int findRepeats(String[] slots) {
        // traverse through the slots and find if symbol is repeated twice or three times, or never
        for (int i = 0; i < slots.length; i++) {
            int numOfTimes = 0;
            // creating nested for loop structure to compare current element to other elements in list
            for (int j = 0; j < slots.length; j++) {
                // checking if current value is equal to other elements in list {j}
                if (slots[i] == slots[j]) { 
                    numOfTimes++; // must always increment numOfTimes, even if it is the same element
                }
            }
            // numOfTimes is two --> an element is repeated twice --> double money
            // numOfTimes is three --> an element is repeated three times --> triple money
            if (numOfTimes == 2) {
                return 2;
            } else if (numOfTimes == 3) {
                return 3;
            }
            // if this specific element is not repeated at all, set numOfTimes back to 0 for the next element being compared
            numOfTimes = 0;
        }
        // if numOfTimes is not repeated at all, or numOfTimes == 0, then return 0 to let user know that they have
        // won nothing, because there are no repeats in the slot
        return 0;
    }

    // calculateBet {numOfRepeats, betAmount} returns totalMoney
    // will check profit earned or lost with bet amount
    // numOfRepeats = 2 --> bet amount doubles
    // numOfRepeats = 3 --> bet amount triples
    // numOfRepeats = 0 --> bet amount should be subtracted from total
       // will be done by returning 0, and betAmount will later be subtracted from total in main method
    public static int calculateBet(int numOfRepeats, int betAmount) {
        // use conditionals to determine final profit user gains
        if (numOfRepeats == 2) {
            return betAmount*2;
        } else if (numOfRepeats == 3) {
            return betAmount*3;
        } else { /*if nothing is repeated*/
            return 0;
        }
    }

    // calculateTotal {profit, total, betAmount} -> calculate total with all found
    public static int calculateTotal(int profit, int total, int betAmount) {
        total -= betAmount;
        if (profit != 0) {
            return total += profit;
        } else {
            return total;
        }
    }

    // void method which creates an animation for slots displaying
    // this extension was inspired with chatgpt, specifically using \r to print out the same line over and over again
    // each iteration, it changes the slot symbols 10 times, with a 200 ms delay each time for an animation
    public static void animation(String[] slots, Random rand) {
        // make an animation for the slot machine to be "spinning"
        System.out.println("spinning...");
        for (int i = 0; i < NUM_OF_SPINS; i++) {  
            slots = getSlot(slots, rand);  // get new list of slots each iteration

            // if we print this without \r our slots will be printed multiple times, meaning multiple lists will be shown
            // However, we want to make sure the specific elements in the list are being changed, and not printing new lists each time
            System.out.print("\r" + Arrays.toString(slots));
           
            // using try and catch to prevent exceptions
            try {
                Thread.sleep(DELAY_SPIN); // thread to add 200ms animation effect
            } catch (Exception e) {
                // if exception is thrown for Threads, keep going with the code
            }
        }
    }

    // from gemini ai, I searched up how to clear console on java this is the result that I got
    // finds the operating system that the code is running on, and runs a command based on what the os is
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