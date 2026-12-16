import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class JukeBox {
    public static void main(String[] args) {  
        // Specify the path to the audio file
        intro();

        // Add a delay to the program execution
        // This delay is used to create an animation effect when the program starts
        delay(1200);
        clearConsole();

        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);
        // I can't include the songs because I don't have permission to redistribute them.
        // Add your own MP3 files to the Song Files folder.
        String[] files = new File("Song Files").list((dir, name) ->
                name.toLowerCase(java.util.Locale.ROOT).endsWith(".mp3")
                        && new File(dir, name).isFile());
        if (files == null || files.length == 0) {
            System.out.println("Add an MP3 to the Song Files folder, then run JukeBox again.");
            return;
        }
        java.util.Arrays.sort(files, String.CASE_INSENSITIVE_ORDER);
        Clip clip = null;
        try {
            clip = loadSong(chosenAudio(files, input));

            // Display instructions for the user
            instructions();
            String response = "";

            while (!response.equals("Q") && input.hasNext()) {
                response = input.next().toUpperCase();

                // create a switch case for what the user inputs3
                // use break to actually exit the switch when the input is found, instead of just moving to the next case
                switch (response) {
                    case "P": clip.start(); break; // start the clip, to play the audio 
                    case "S": clip.stop(); break;// stop the clip, to stop the audio
                    case "R": clip.setMicrosecondPosition(0); break; // restart the clip, to start the audio from the beginning
                    case "Q": clip.close(); break; // close the clip and stop the audio file 
                    case "T": 
                                // user input store as variable
                                // clip.set ms position with the variable
                                clip.stop();
                                System.out.print("Enter timestamp in seconds: ");
                                
                                int time = 0; // variable to store the timestamp
                                while (true) { // loop until a valid input is received
                                    try {
                                        time = input.nextInt(); // get user input for the timestamp

                                        while (time < 0 || time > clip.getMicrosecondLength() / 1000000) { // check if the input is valid
                                            // check if the input is valid
                                            System.out.print("Invalid timestamp. Please try again: ");
                                            time = input.nextInt(); // get user input again
                                        }

                                        break; // exit the loop if input is valid
                                        
                                    } catch (InputMismatchException e) {
                                        System.out.print("Invalid input. Please enter a number: ");
                                        input.nextLine(); // clear the invalid input
                                    }
                                }
                                
                                // set the clip position to the specified timestamp and start playing
                                clip.setMicrosecondPosition(time * 1000000L);
                                clip.start();
                                break;
                    case "N": clip.close();
                                clip = loadSong(chosenAudio(files, input));
                                instructions(); // display instructions again for the user
                                break;
                    // default is a case to handle any input that is not in one of the cases above
                    default: System.out.print("Invalid input. Please try again. "); break; // if the user inputs anything else, display an error message
                }
            }
        } 

        /* ***Handle any exceptions that may occur during audio playback*** */
        catch (java.util.NoSuchElementException e) {
            return;
        }
        catch(FileNotFoundException e) {
            clearConsole();
            // Handle the exception for file not found
            System.out.println("File not found");
        }
        catch (LineUnavailableException | IllegalArgumentException e) {
            clearConsole();
            // Handle the exception for unavailable audio line
            System.out.println("Unable to access the audio line:");
        }
        catch(UnsupportedAudioFileException e) {
            clearConsole();
            // Handle the exception for unsupported audio file format
            System.out.println("Audio file format not supported:");
        }
        catch(IOException e) {
            clearConsole();
            // Handle the exception for I/O errors
            System.out.println("Could not load the track. Check that FFmpeg is on PATH. " + e.getMessage());
        }
        finally {
            if (clip != null) clip.close();
            // Close the scanner to avoid resource leaks
            System.out.println("***********************");
            System.out.println("Bye!");
            delay(600);
            input.close(); // close the scanner object to avoid resource leaks
        }
    }

    // Java Sound needs decoded audio. Keep the original MP3 untouched.
    static void decode(File source, File output) throws IOException {
        Process decoder = new ProcessBuilder("ffmpeg", "-nostdin", "-v", "error", "-y",
                "-i", source.getAbsolutePath(), "-vn", "-ac", "2", "-ar", "44100",
                "-c:a", "pcm_s16le", output.getAbsolutePath()).inheritIO().start();
        try {
            if (decoder.waitFor() != 0) throw new IOException("Invalid or unreadable MP3.");
        } catch (InterruptedException e) {
            decoder.destroyForcibly();
            Thread.currentThread().interrupt();
            throw new IOException("Decoding interrupted.", e);
        }
    }

    static Clip loadSong(String name) throws IOException, UnsupportedAudioFileException,
            LineUnavailableException {
        File wav = File.createTempFile("jukebox-", ".wav");
        try {
            decode(new File("Song Files", name), wav);
            try (AudioInputStream audio = AudioSystem.getAudioInputStream(wav)) {
                Clip clip = AudioSystem.getClip();
                try {
                    clip.open(audio);
                    return clip;
                } catch (IOException | LineUnavailableException | RuntimeException e) {
                    clip.close();
                    throw e;
                }
            }
        } finally {
            if (!wav.delete()) wav.deleteOnExit();
        }
    }

    // clearconsole method to clear the console screen
    // This method uses the ProcessBuilder class to execute the clear command
    public static void clearConsole() {
        try {
            String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            // Handle any exceptions that may occur while clearing the console
            System.out.println("Error clearing console: " + e.getMessage());
        }
    }

    // intro method to display the intro message
    public static void intro() {
        // clear the console and display the intro message
        clearConsole();
        System.out.println("***********************");
        System.out.println("Welcome to the JukeBox!");
        System.out.println("***********************");
        System.out.println();
    }

    // instructions method to display the instructions for the JukeBox
    public static void instructions() {
        // clear the console and display the instructions
        clearConsole();
        System.out.println("**********************");
        System.out.println("Instructions: ");
        System.out.println("P - Play the song");
        System.out.println("S - Stop the song");
        System.out.println("R - Restart the song");
        System.out.println("Q - Quit the JukeBox");
        System.out.println("N - Choose a new song");
        System.out.println("T - Skip to a timestamp in the song (in seconds)");
        System.out.print("What would you like to do? ");
    }
    
    // delay method to add a delay in the program execution
    public static void delay(int ms) {
        // clear the console and display the delay message
        try {
            Thread.sleep(ms); // thread to add inputted animation effect in milliseconds
        } catch (InterruptedException e) {
            // if exception is thrown for Threads, continue with code
        }
    }

    // randAudio method to generate a random audio file path from the array of file paths
    public static String chosenAudio(String[] files, Scanner input) {
        // clear the console and display the available songs
        clearConsole();
        // Generate all songs available
        System.out.println("Available songs: ");
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ": " + files[i]);
        }

        // Prompt the user to choose a song
        System.out.print("Please choose a song by entering the number of the song you want to play: ");

        while (true) { // loop until a valid input is received
            if (!input.hasNext()) throw new java.util.NoSuchElementException();
            try {
                int choice = input.nextInt(); // get user input for the song choice
                while (choice < 1 || choice > files.length) { // check if the input is valid
                    System.out.print("Song number out of range. Please try again: ");
                    choice = input.nextInt(); // get user input again
                }
                return files[choice - 1]; // return the file path of the chosen song
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Please enter a number. ");
                input.next(); // clear the invalid input
            }
        }
    }
}