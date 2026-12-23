public class Main {
    public static void main(String[] args) {
        Artist kino = new Artist("Kino", "Soviet Rock", 1988);
        Artist unknown = new Artist("", null, 1800);

        Song packofs = new Song("Пачка сигарет", kino, 269);
        Song songwow = new Song("Песня без слов", kino, 307);
        Song noName = new Song(null, null, -5);

        Playlist road = new Playlist("Road trip", 10);
        Playlist gym = new Playlist("Gym", 2);

        road.add(packofs);
        road.add(songwow);
        road.add(noName);
        gym.add(packofs);

        System.out.println(kino);
        System.out.println(unknown);
        System.out.println("Add same song again: " + road.add(packofs));

        System.out.println("Like before play: " + packofs.like());
        road.playAll();
        gym.playAll();
        System.out.println("Like after play: " + packofs.like());
        System.out.println("Like rate: " + packofs.likeRate());

        road.moveUp(1);
        System.out.println();
        System.out.println(road);
        for (int i = 0; i < road.getCount(); i++) {
            System.out.println((i + 1) + ". " + road.get(i));
        }

        System.out.println();
        System.out.println("Most played: " + road.mostPlayed());
        System.out.println("Removed: " + road.remove(0));
        System.out.println(road);
        System.out.println(gym);
    }
}