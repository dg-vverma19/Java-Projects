# Java Projects

## [JukeBox](JukeBox.java)

A terminal music player that lets you browse local MP3s, play and pause tracks, and jump to a specific second. I built it to practice Java file handling, keyboard input and playback controls.

### Run locally

1. Install a JDK (tested with JDK 21) and [FFmpeg](https://ffmpeg.org/download.html). Check that `javac -version` and `ffmpeg -version` work in your terminal.
2. Put your own MP3s in the [Song Files](Song%20Files/) folder. I can't provide the original recordings because I don't have permission to redistribute them.
3. Open a terminal in the folder containing this README and run the commands below.

```sh
javac -encoding UTF-8 JukeBox.java
java JukeBox
```

Choose a song by number, then type **P** and press Enter. The player lists filenames alphabetically.

| Command | Action |
| --- | --- |
| P | Play or resume |
| S | Pause |
| R | Return to the beginning |
| T | Enter a timestamp in whole seconds and play from there |
| N | Select another song |
| Q | Quit |

### How playback works

FFmpeg decodes the selected MP3 to a temporary PCM WAV file. Java Sound loads it into a Clip, and the player removes the temporary file. Your MP3 stays unchanged. Longer tracks require more memory and may take a moment to open.
