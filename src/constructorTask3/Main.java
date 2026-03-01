package constructorTask3;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book();
        Book book2 = new Book("1984", "George Orwell");
        Book book3 = new Book("The Hobbit", "J.R.R. Tolkien", 67.67);

        book1.printInfo();
        book2.printInfo();
        book3.printInfo();
    }
}