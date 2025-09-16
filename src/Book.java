import java.util.Objects;

public class Book {

    private String title;
    private Author full;
    private int year;

    public Book (String title, Author full, int year) {
        this.title = title;
        this.full = full;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public Author getFull() {
        return full;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return year == book.year && Objects.equals(title, book.title) && Objects.equals(full, book.full);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, full, year);
    }

    public String toString() {
        return "Название книги: " + this.title + ", " + full.toString() + ", Год издания: " + this.year;
    }
}