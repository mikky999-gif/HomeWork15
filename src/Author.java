public class Author {
    private String name;
    private String surname;

    public Author (String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    @Override
    public boolean equals(Object other) {
        if (this.getClass() != other.getClass()) {
            return false;
        }
        Author author2 = (Author) other;
        return surname.equals(author2.surname);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(surname);
    }

    public String toString () {
        return "Имя автора: " + this.name + ", Фамилия автора: " + this.surname;
    }
}