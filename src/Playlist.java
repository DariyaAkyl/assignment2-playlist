public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        if (name == null || name.isBlank()) {
            this.name = "New playlist";
        } else {
            this.name = name;
        }

        int invalidCapacity = capacity;
        if (invalidCapacity < 1) {
            invalidCapacity = 1;
        } else if (invalidCapacity > 100) {
            invalidCapacity = 100;
        }

        this.songs = new Song[invalidCapacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }
    public int getCount() {
        return count;
    }
    public int getCapacity() {
        return songs.length;
    }

    public boolean add(Song song) {
        if (song == null || count >= songs.length) {
            return false;
        }
        for (int i =0; i < count; i++) {
            if (songs[i] == song) {
                return false;
            }
        }
        songs[count] = song;
        count++;
        return true;
    }

    public Song get(int index) {
        if(index < 0 || index >= count) {
            return null;
        }
        return songs[index];
    }

    public Song remove(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        Song removed = songs[index];
        for(int i = index; i < count - 1; i++) {
            songs[i] = songs[i+1];
        }
        count--;
        songs[count] = null;
        return removed;
    }

    public boolean moveUp(int index) {
        if (index <= 0 || index >= count) {
            return false;
        }
        Song box = songs[index - 1];
        songs[index - 1]= songs[index];
        songs[index] = box;
        return true;
    }
    public void playAll() {
        for(int i = 0; i < count; i++) {
            if(songs[i] != null) {
                songs[i].play();
            }
        }
    }

    public int totalSeconds() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            if(songs[i] != null) {
                total = total + songs[i].getSeconds();
            }
        }
        return total;
    }

    public Song mostPlayed() {
        if (count == 0) {
            return null;
        }
        Song mostListened = songs[0];
        for (int i = 1; i < count; i++) {
            if (songs[i].getPlays() > mostListened.getPlays()) {
                mostListened = songs[i];
            }
        }
        return mostListened;
    }

    public Song[] getSongs() {
        Song[] copy = new Song[count];
        for (int i = 0; i < count; i++) {
            copy[i] = songs[i];
        }
        return copy;
    }

    public String toString() {
        int total = totalSeconds();
        int minutes = total / 60;
        int seconds = total % 60;
        String durationText = String.format("%d:%02d", minutes, seconds);
        return name + " (" + count + "/" + songs.length + ", " + durationText + ")";
    }

    public void printReport() {
        System.out.println(toString());
        for(int i = 0; i < count; i++) {
            System.out.println((i+1) + ". " + songs[i]);
        }
    }
}
