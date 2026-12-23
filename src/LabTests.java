public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist(" ", null, 2027);
        check("default name", a.getName().equals("Unknown artist"));
        check("default genre", a.getGenre().equals("other"));
        check("unknown year", a.getDebutYear() == 0 && !a.isActiveIn(2026));

        Song s = new Song("A", null, 185);
        check("duration", s.duration().equals("3:05"));
        check("unknown length", new Song("B", a, 3601).duration().equals("-:--"));
        check("like without play", !s.like());
        s.play();
        check("one like per play", s.like() && !s.like());
        check("like rate", s.likeRate() == 1.0);

        Playlist p = new Playlist(null, 0);
        check("min capacity", p.getCapacity() == 1);
        check("max capacity", new Playlist("x", 500).getCapacity() == 100);
        check("empty most played", p.mostPlayed() == null);
        check("add", p.add(s));
        check("full", !p.add(new Song("C", a, 10)));
        check("bad index", p.get(-1) == null && p.remove(5) == null && !p.moveUp(0));
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("copy is safe", p.get(0) == s);
        check("remove", p.remove(0) == s && p.getCount() == 0);

        Playlist q = new Playlist("Q", 3);
        Song x = new Song("X", a, 60);
        Song y = new Song("Y", a, 30);
        q.add(x);
        q.add(y);
        check("duplicate", !q.add(x) && !q.add(null));
        check("total", q.totalSeconds() == 90);
        check("tie gives first", q.mostPlayed() == x);
        check("move up", q.moveUp(1) && q.get(0) == y);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}