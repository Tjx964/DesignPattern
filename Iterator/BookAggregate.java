package Iterator;

import java.util.ArrayList;
import java.util.List;

public class BookAggregate implements Aggregate {
    private List<String> books = new ArrayList<>();

    public void addBook(String book) {
        books.add(book);
    }

    public List<String> getBooks() {
        return books;
    }

    @Override
    public Iterator createIterator() {
        return new BookIterator(this);
    }
}
