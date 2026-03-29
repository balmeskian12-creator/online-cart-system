package model;

/**
 * Represents a book product.
 * Demonstrates INHERITANCE from Product and POLYMORPHISM.
 */
public class Book extends Product {

    private String author;
    private String isbn;
    private String genre;
    private static final double BOOK_DISCOUNT = 0.08; // 8% discount

    /**
     * Constructs a Book product.
     * @param productId unique ID
     * @param name      book title
     * @param price     price
     * @param stock     available copies
     * @param author    author name
     * @param isbn      ISBN number
     * @param genre     book genre
     */
    public Book(String productId, String name, double price, int stock,
                String author, String isbn, String genre) {
        super(productId, name, price, stock, "Books");
        this.author = author;
        this.isbn = isbn;
        this.genre = genre;
    }

    /** @return the author */
    public String getAuthor() { return author; }

    /** @return the ISBN */
    public String getIsbn() { return isbn; }

    /** @return the genre */
    public String getGenre() { return genre; }

    /**
     * Books get 8% discount.
     * POLYMORPHISM: overrides abstract method from Product.
     * @return discounted price
     */
    @Override
    public double getDiscountedPrice() {
        return getPrice() * (1 - BOOK_DISCOUNT);
    }

    /**
     * POLYMORPHISM: overrides abstract method from Product.
     * @return formatted product description
     */
    @Override
    public String getDescription() {
        return String.format(
            "Book | \"%s\" by %s | Genre: %s | ISBN: %s | PHP %.2f (8%% off: PHP %.2f)",
            getName(), author, genre, isbn, getPrice(), getDiscountedPrice()
        );
    }

    @Override
    public String toString() {
        return super.toString() + " [Book | " + author + " | " + genre + "]";
    }
}