import java.util.Objects;

public class Artist {
    private String name;
    private String country;
    private int birthYear;

    public Artist(String name, String country, int birthYear) {
        this.name = name;
        this.country = country;
        setBirthYear(birthYear);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        if (birthYear > 1000 && birthYear <= 2026) {
            this.birthYear = birthYear;
        }
    }

    public int getAgeInYear(int year) {
        return year - birthYear;
    }

    @Override
    public String toString() {
        return "Artist{name='" + name + "', country='" + country + "', birthYear=" + birthYear + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Artist other)) return false;
        return birthYear == other.birthYear
                && Objects.equals(name, other.name)
                && Objects.equals(country, other.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, country, birthYear);
    }
}