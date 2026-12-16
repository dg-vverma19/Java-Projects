# Java Projects

Three standalone console programs I built while learning Java. They cover local audio playback, random word selection, and interactive terminal menus.

## Projects

### [JukeBox](Java-Projects/JukeBox.java)

A local music player that scans a folder for MP3s and lists them alphabetically. FFmpeg decodes the selected track into a temporary WAV file so Java Sound can play it. The original MP3 stays unchanged.

Choose a track by number, then enter a command.

| Key | Action |
| --- | --- |
| P | Play or resume |
| S | Pause |
| R | Return to the beginning |
| T | Jump to a timestamp in seconds |
| N | Choose another track |
| Q | Quit |

### [Random Quote Generator](Dumb.java)

A playful take on motivational quotes. The program randomly picks 5 to 15 words from a shared list of nouns, verbs, and adjectives. It skips grammar rules, so the result can be more entertaining than inspiring.

### Slot Machine

`SlotMachine.java` is a console-based slot machine simulation.

## Run locally

Install a Java Development Kit (JDK 17 or newer). Start each example from the repository’s top-level folder.

**Random Quote Generator**

```sh
javac Dumb.java
java Dumb
```

**JukeBox**

Install [FFmpeg](https://ffmpeg.org/download.html) and check that `ffmpeg -version` works in your terminal. Place your own MP3s in [Song Files](Java-Projects/Song%20Files/). The recordings are excluded because I don't have permission to redistribute them.

```sh
cd Java-Projects
javac -encoding UTF-8 JukeBox.java
java JukeBox
```

Keep the terminal in the folder containing `JukeBox.java` while running the player. It looks for the song folder relative to that location.
