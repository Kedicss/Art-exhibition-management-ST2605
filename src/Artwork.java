import java.util.Objects;

public class Artwork {
    private String title;
    private Artist artist;
    private int yearCreated;
    private double price;

    public Artwork(String title, Artist artist, int yearCreated, double price) {
        this.title = title;
        this.artist = artist;
        setYearCreated(yearCreated);
        setPrice(price);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public int getYearCreated() {
        return yearCreated;
    }

    public void setYearCreated(int yearCreated) {
        if (yearCreated > 1000 && yearCreated <= 2026) {
            this.yearCreated = yearCreated;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public boolean isClassic(int currentYear) {
        return (currentYear - yearCreated) >= 50;
    }

    @Override
    public String toString() {
        return "Artwork{title='" + title + "', artist='" + artist.getName()
                + "', yearCreated=" + yearCreated + ", price=" + price + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Artwork other)) return false;
        return yearCreated == other.yearCreated
                && Double.compare(other.price, price) == 0
                && Objects.equals(title, other.title)
                && Objects.equals(artist, other.artist);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, artist, yearCreated, price);
    }
}