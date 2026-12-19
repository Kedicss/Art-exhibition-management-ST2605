import java.util.Objects;

public class Gallery {
    private String name;
    private String city;
    private int capacity;

    public Gallery(String name, String city, int capacity) {
        this.name = name;
        this.city = city;
        setCapacity(capacity);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    public boolean hasSpaceFor(int artworksCount) {
        return artworksCount <= capacity;
    }

    @Override
    public String toString() {
        return "Gallery{name='" + name + "', city='" + city + "', capacity=" + capacity + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Gallery other)) return false;
        return capacity == other.capacity
                && Objects.equals(name, other.name)
                && Objects.equals(city, other.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, city, capacity);
    }
}