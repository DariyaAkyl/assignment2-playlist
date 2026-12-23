public class Main {
    public static void main(String[] args) {
        Artist top = new Artist("Twenty Øne Piløts", "alternative", 2009);
        Artist vs = new Artist("Valentin Strykalo","indie rock", 2010);

        Song songOne = new Song("Taxi Cab", top, 286);
        Song songTwo = new Song("Holding on to You", top, 264);
        Song songThree = new Song("dariya--", vs, 294 );
        Song songFour = new Song("Graveyard of airplanes", vs, 352);

        Artist invalidArtist = new Artist(" ", " ", 1111);
        Song invalidSong = new Song(null, null, 9999);

        System.out.println("INVALIDS");
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);
        System.out.println();

        Playlist vibes = new Playlist("vibes", 10);
        vibes.add(songOne);
        vibes.add(songTwo);
        vibes.add(songThree);

        Playlist blues = new Playlist("blues", 10);
        blues.add(songTwo);
        blues.add(songFour);

        vibes.playAll();
        vibes.playAll();
        blues.playAll();

        songTwo.play();
        songTwo.play();

        songOne.like();
        songTwo.like();
        songThree.like();
        songFour.like();

        System.out.println("REPORTS");
        vibes.printReport();
        System.out.println();
        blues.printReport();
        System.out.println();

        System.out.println("SHARED SONGS:");
        System.out.println("In vibes: " + vibes.get(1).getTitle() + " plays = " + vibes.get(1).getPlays());
        System.out.println("In blues: " + blues.get(0).getTitle() + " plays = " + blues.get(0).getPlays());
        System.out.println("Same songs: " + (vibes.get(1) == blues.get(0)));
        System.out.println();

        System.out.println("PLAYLIST:");
        System.out.println("Most played in vibes: " + vibes.mostPlayed());
        boolean move = vibes.moveUp(2);
        System.out.println("moveup(2) success: " + move);
        Song remove = vibes.remove(1);
        System.out.println("Removed from index 1: " + remove);
        System.out.println("After moving and removing: " );
        vibes.printReport();
        System.out.println();

        System.out.println("GETSONGS COPY:");
        Song[] copy = blues.getSongs();
        copy[0] = null;
        System.out.println("copy[0] is now: " + copy[0]);
        System.out.println("blues.get(0) is still: " + blues.get(0));
    }
}