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
    public boolean equals(Object other) {
        if (this.getClass() != other.getClass()) {
            return false;
        }
        Book book2 = (Book) other;
        return title.equals(book2.title);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(title);
    }

    public String toString() {
  //      return "Название книги: " + this.title + ", Автор: " + this.full + ", Год издания: " + this.year;
        return "Название книги: " + this.title + ", Автор: " + full.getName() + " " + full.getSurname() + ", Год издания: " + this.year;

    }
}