public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int year;
    private final int pages;

    public Book(String isbn, String title, String author, int year, int pages) {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("isbn не должен быть пустым");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title не должен быть пустым");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("author не должен быть пустым");
        }
        if (year < 1450 || year > 2026) {
            throw new IllegalArgumentException("year должен быть от 1450 до 2026");
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("pages должен быть больше 0");
        }

        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.pages = pages;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Book))
            return false;
        Book book = (Book) o;

        return isbn.equals(book.isbn);
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }

    @Override
    public String toString() {
        return "Book{isbn='" + isbn + "', title='" + title + "', author='" + author + "', year=" + year + ", pages=" + pages + '}';
    }
}
