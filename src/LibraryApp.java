public class LibraryApp {
    public static void main(String[] args) {
        Author tolkien = new Author("Джон", "Толкин");
        Author rowling = new Author("Джоан", "Роулинг");

        Book book1 = new Book("Властелин колец", tolkien, 1954);
        Book book2 = new Book("Гарри Поттер и философский камень", rowling, 1997);

        System.out.println("Книги до изменения:");
        System.out.println(book1);
        System.out.println(book2);

        book1.setYear(1955);

        System.out.println("\nПосле изменения года публикации первой книги.:");
        System.out.println(book1);
        System.out.println(book2);
    }
}