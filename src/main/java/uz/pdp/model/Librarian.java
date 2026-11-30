package uz.pdp.model;

// c-namespace -> konstruktor orqali to'ldiriladi
public class Librarian {
    private final String fullName;
    private final int experience;

    public Librarian(String fullName, int experience) {
        this.fullName = fullName;
        this.experience = experience;
    }

    public String getFullName() { return fullName; }
    public int getExperience() { return experience; }

    @Override
    public String toString() {
        return "Librarian{fullName='" + fullName + "', experience=" + experience + " yil}";
    }
}
