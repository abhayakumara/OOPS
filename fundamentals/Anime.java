public class Anime {
    String name;
    int rating;
    int numberOfEpisodes;

    Anime() {
        System.out.println("Default cons");
        this("One Piece", 100, 1200);
    }

    Anime(String name, int rating, int episodes) {
        this.name = name;
        this.rating = rating;
        this.numberOfEpisodes = episodes;
    }

    Anime(String name, int rating) {
        this(name, rating, -1);
    }

    public void isItExcellant() {
        if (this.rating >= 9.5) {
            System.out.println("It is An Excellant Anime");
        }
    }

}
