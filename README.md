# Assignment 2 - Playlist

## 1. What the program does?
This program is like a small music library built around three classes: Artist, Song, and Playlist. Each class validates inputs and falls back to safe defaults like "Unknown artist" or 0. Songs keep track of how often they are played and liked, and playlists manage track order with plain arrays. Sharing a song between playlists updates its play count everywhere, while getSongs() copies the array so callers cannot mess up the list. So, overall, this project focuses on clean encapsulation, array operations, and safe handling of bad data.

## 2. How to compile and run?
Make sure your Java version is 17 or newer. It needs to be opened from the root of the repository - 'assignment2-playlist/', run:
- the project compiles with:
`javac -d out src/*.java` 
- and runs the simulation with:
`java -cp out Main`
- and runs the unit tests with:
`java -cp out LabTests`

## 3. Screenshots of outputs and diagram
### Diagram:
![Class Diagram](docs/classess.png)

### Main.java:
![Main output](docs/screenshots/main_output.png)

### LabTests.java:
![LabTests output](docs/screenshots/labtests_output.png)

## 4. Questions
### Why may getArtist() return the object itself, while getSongs() must return a new array?
 getArtist() can safely return the Artist object itself because Artist
is immutable(all of its fields are 'private final') - nobody can change its fields from the outside.
 getSongs() must return a new array because outside code can change the
playlist's array (a copy blocks edits to the list order or slots) while still keeping the same Song references.
### Why is the link between Playlist and Song an aggregation?
 A Playlist uses aggregation with Song because songs exist on their own
and can be shared across playlists - removing a song from one playlist or deleting the playlist does not delete the song itself.
### Bug i met and how i fixed it:
 In Main.java, when printing the shared song across two playlists, i
accidentally mixed two indexes: vibes.get(1).getTitle() with vibes.get(0).getPlays(). Because of that, it printed the name of one song with the play count of another. I fixed it by changing both calls to use the same index vibes.get(1).

## 5. AI use
- Tool: Gemini
- What for: Help in Main when i couldn't figure out how to output shared songs and got bugs with indexes.
