package encapsulationTask8;

public class Book {
    private String title;
    private String author;
    private double price;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void applyDiscount(double percentage) {
        if (percentage >= 0 && percentage <= 100) {
            price -= price * (percentage / 100);
        } else {
            System.out.println("Error: Discount percentage must be between 0 and 100");
        }
    }
}