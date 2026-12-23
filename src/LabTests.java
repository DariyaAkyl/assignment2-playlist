public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if(condition) {
            passed++;
            System.out.println("PASS " + name);
        }
        else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        testNormalCases();
        testBoundaryCases();
        testInvalidCases();
        testGetSongsCopy();

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }

    private static void testNormalCases() {
        Artist artist = new Artist("Darkhan Juzz", "indie pop", 2016);
        Song song = new Song("Shyrailym", artist, 315);
        Playlist playlist = new Playlist("aue", 14);

        check("1. normal artist fields", artist.getName().equals("Darkhan Juzz") && artist.getGenre().equals("indie pop") && artist.getDebutYear() == 2016);
        check("2. normal song duration and likes", song.duration().equals("5:15") && !song.like() && song.likeRate() == 0.0);

        song.play();
        song.play();
        boolean firstLike = song.like();
        boolean secondLike = song.like();
        boolean thirdLike = song.like();
        check("3. normal play, like rules and likeRate", firstLike && secondLike && !thirdLike && song.getPlays() == 2 && song.getLikes() == 2 && song.likeRate() == 1.0);
        check("4. normal playlist add, moveUp, mostPlayed, totalSeconds", playlist.add(song) && playlist.getCount() == 1 && playlist.totalSeconds() == 315 && playlist.mostPlayed() == song);
    }


    private static void testBoundaryCases() {
        Artist minYearArtist = new Artist("Oldies", "jazz", 1900);
        Artist maxYearArtist = new Artist("Kiddos", "pop", 2026);
        check("5. boundary artist debut years 1900 and 2026", minYearArtist.isActiveIn(1900) && !minYearArtist.isActiveIn(1899) && maxYearArtist.isActiveIn(2026) && minYearArtist.getDebutYear() == 1900 && maxYearArtist.getDebutYear() == 2026);

        Song minSec = new Song("Short", minYearArtist, 1);
        Song maxSec = new Song("Long", maxYearArtist, 3600);
        check("6. boundary song seconds 1 and 3600", minSec.getSeconds() == 1 && minSec.duration().equals("0:01") && maxSec.getSeconds() == 3600 && maxSec.duration().equals("60:00"));

        Playlist minCapacity = new Playlist("minimum", 0);
        Playlist maxCapacity = new Playlist("Maximum", 500);
        check("7. boundary playlist capacity from 1 to 100", minCapacity.getCapacity() == 1 && maxCapacity.getCapacity() == 100);

        Playlist swaplist = new Playlist("Swap", 5);
        swaplist.add(minSec);
        swaplist.add(maxSec);
        boolean moves = swaplist.moveUp(1);
        check("8. boundary moveUp index 1 swaps to 0", moves && swaplist.get(0) == maxSec && swaplist.get(1) == minSec);
    }

    private static void testInvalidCases() {
        Artist badArtist = new Artist(" ", null, 2069);
        check("9. invalid artist", badArtist.getName().equals("Unknown artist") && badArtist.getGenre().equals("other") && badArtist.getDebutYear() == 0 && !badArtist.isActiveIn(2026));

        Song badSong = new Song("", null, 5555);
        check("10. invalid song", badSong.getTitle().equals("Untitled") && badSong.getArtist().getName().equals("Unknown artist") && badSong.getSeconds() == 0 && badSong.duration().equals("-:--"));

        Playlist list = new Playlist(null, 2);
        Song firstSong = new Song("One", badArtist, 88);
        Song secondSong = new Song("Two", badArtist, 99);
        Song thirdSong = new Song("Three", badArtist, 111);
        list.add(firstSong);
        list.add(secondSong);
        check("11. invalid playlist", !list.add(null) && !list.add(firstSong) && !list.add(thirdSong) && list.get(-1) == null && list.get(2) == null && list.remove(5) == null && !list. moveUp(0) && !list.moveUp(2));

        Playlist empty = new Playlist("Empty", 5);
        check("12. invalid mostPlayed on empty playlist", empty.mostPlayed() == null);
    }

    private static void testGetSongsCopy() {
        Artist demoArtist = new Artist("Someone", "rock", 2022);
        Song songOne = new Song("Abcdefg", demoArtist, 144);
        Song songTwo = new Song("Hijklmnop", demoArtist, 201);
        Playlist copylist = new Playlist("CheckCopy", 5);
        copylist.add(songOne);
        copylist.add(songTwo);
        Song[] copy = copylist.getSongs();
        copy[0] = null;
        check("13. getSongs returns a copy", copy.length == 2 && copylist.getCount() == 2 && copylist.get(0) == songOne && copylist.get(1) == songTwo);
    }
}

