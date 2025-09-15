public class App {
    public static void main(String[] args) {
        System.out.println("Добро пожаловать в нашу библиотеку!");

        Author author1 = new Author("Alexsander", "Pushkin");
        System.out.println("Автор 1: " + author1.getName() + " " + author1.getSurname());
        Book book1 = new Book("Capitan`s daughter", author1, 2015);
        System.out.println("Книга 1: " + book1.getTitle() + " " + book1.getFull().getName() + " " + book1.getFull().getSurname() + " " + book1.getYear());

        Author author2 = new Author("Mikail", "Prishvin");
        System.out.println("Автор 2: " + author2.getName() + " " + author2.getSurname());
        Book book2 = new Book("Eyes of the earth", author2, 2020);
        System.out.println("Книга 2: " + book2.getTitle() + " " + book2.getFull().getName() + " " + book2.getFull().getSurname() + " " + book2.getYear());

        book2.setYear(1987);
        System.out.println("Новый год издания книги 2 - " + book2.getYear());

        System.out.println(author1);
        System.out.println(book1);
        System.out.println(author2);
        System.out.println(book2);
        System.out.println(author1.equals(author2));
        System.out.println(book1.equals(book2));
    }
}
