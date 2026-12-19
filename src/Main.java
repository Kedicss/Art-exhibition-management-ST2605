public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Abylkhan Kasteev", "Kazakhstan", 1904);
        Artist artist2 = new Artist("Claude Monet", "France", 1840);
        Artist artist1Copy = new Artist("Abylkhan Kasteev", "Kazakhstan", 1904);

        Artwork artwork1 = new Artwork("Turksib", artist1, 1932, 120000);
        Artwork artwork2 = new Artwork("Water Lilies", artist2, 1916, 250000);

        Gallery gallery1 = new Gallery("National Museum Hall", "Astana", 40);
        Gallery gallery2 = new Gallery("Modern Art Space", "Almaty", 25);

        System.out.println(artist1);
        System.out.println(artist2);
        System.out.println(artwork1);
        System.out.println(artwork2);
        System.out.println(gallery1);
        System.out.println(gallery2);

        System.out.println("artist1 age in 1970: " + artist1.getAgeInYear(1970));
        System.out.println("artwork1 is classic: " + artwork1.isClassic(2026));
        System.out.println("gallery2 fits 30 artworks: " + gallery2.hasSpaceFor(30));

        System.out.println("artist1 equals artist1Copy: " + artist1.equals(artist1Copy));
        System.out.println("artist1 equals artist2: " + artist1.equals(artist2));

        if (artwork1.getPrice() > artwork2.getPrice()) {
            System.out.println(artwork1.getTitle() + " is more expensive than " + artwork2.getTitle());
        } else if (artwork1.getPrice() < artwork2.getPrice()) {
            System.out.println(artwork2.getTitle() + " is more expensive than " + artwork1.getTitle());
        } else {
            System.out.println("Both artworks have the same price");
        }

        if (gallery1.getCapacity() > gallery2.getCapacity()) {
            System.out.println(gallery1.getName() + " has larger capacity than " + gallery2.getName());
        }

        artwork1.setPrice(135000);
        System.out.println("Updated price for " + artwork1.getTitle() + ": " + artwork1.getPrice());
    }
}