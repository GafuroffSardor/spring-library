package uz.pdp.model;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Library {
    private String name;
    private String address;
    private List<String> genres;
    private Set<String> languages;
    private Map<String, Integer> shelves; // javon nomi -> kitoblar soni

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public List<String> getGenres() { return genres; }
    public void setGenres(List<String> genres) { this.genres = genres; }

    public Set<String> getLanguages() { return languages; }
    public void setLanguages(Set<String> languages) { this.languages = languages; }

    public Map<String, Integer> getShelves() { return shelves; }
    public void setShelves(Map<String, Integer> shelves) { this.shelves = shelves; }

    @Override
    public String toString() {
        return "Library{" +
                "\n  name='" + name + "'" +
                "\n  address='" + address + "'" +
                "\n  genres=" + genres + " (" + genres.getClass().getSimpleName() + ")" +
                "\n  languages=" + languages + " (" + languages.getClass().getSimpleName() + ")" +
                "\n  shelves=" + shelves + " (" + shelves.getClass().getSimpleName() + ")" +
                "\n}";
    }
}
