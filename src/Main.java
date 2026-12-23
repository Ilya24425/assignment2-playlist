public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Wolves", "rock", 2010);

        Song ilya = new Song("Ilya", aru, 185);
        Song night = new Song("Night City", aru, 210);
        Song wind = new Song("Wind", steppe, 240);
        Song road = new Song("Long Road", steppe, 199);

        System.out.println("=== Invalid data ===");
        System.out.println(new Artist("  ", null, 1500));
        System.out.println(new Song(null, null, -5));

        Playlist morning = new Playlist("Morning", 10);
        morning.add(ilya);
        morning.add(night);
        morning.add(wind);

        Playlist gym = new Playlist("Gym", 5);
        gym.add(road);
        gym.add(ilya);

        morning.playAll();
        morning.playAll();
        gym.playAll();
        ilya.like();
        ilya.like();
        wind.like();

        System.out.println("\n=== Reports ===");
        morning.printReport();
        gym.printReport();

        System.out.println("\n=== Shared song ===");
        System.out.println("Plays in Morning: " + morning.get(0).getPlays());
        System.out.println("Plays in Gym: " + gym.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(0) == gym.get(1)));

        System.out.println("\n=== moveUp, remove, mostPlayed ===");
        morning.moveUp(2);
        morning.printReport();
        System.out.println("Removed: " + morning.remove(0));
        morning.printReport();
        System.out.println("Most played: " + morning.mostPlayed());

        System.out.println("\n=== getSongs() returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("copy[0] = " + copy[0]);
        System.out.println("playlist get(0) = " + morning.get(0));
    }
}
