public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        Song a = new Song("A", artist, 185);
        Song b = new Song("B", artist, 100);

        // normal
        check("artist toString", artist.toString().equals("Aru Nova (pop, since 2018)"));
        check("duration 3:05", a.duration().equals("3:05"));
        Playlist p = new Playlist("Test", 2);
        check("add song", p.add(a) && p.getCount() == 1);
        a.play();
        a.play();
        a.like();
        check("likeRate is 0.5", a.likeRate() == 0.5);

        // boundary
        check("year 1900 is kept", new Artist("X", "pop", 1900).getDebutYear() == 1900);
        check("3600 seconds is kept", new Song("X", artist, 3600).getSeconds() == 3600);
        check("capacity 101 becomes 100", new Playlist("X", 101).getCapacity() == 100);
        check("capacity 0 becomes 1", new Playlist("X", 0).getCapacity() == 1);

        // invalid
        check("blank name", new Artist(" ", "pop", 2000).getName().equals("Unknown artist"));
        check("3601 seconds is unknown", new Song("X", artist, 3601).duration().equals("-:--"));
        check("like without play", !b.like() && b.getLikes() == 0);
        check("add null", !p.add(null));
        check("add duplicate", !p.add(a));
        check("bad remove index", p.remove(5) == null);
        check("moveUp(0)", !p.moveUp(0));

        // playlist logic and copy
        p.add(b);
        check("add to full playlist", !p.add(new Song("C", artist, 50)));
        check("mostPlayed", p.mostPlayed() == a);
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", p.get(0) == a);
        check("remove shifts songs", p.remove(0) == a && p.get(0) == b && p.get(1) == null);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
