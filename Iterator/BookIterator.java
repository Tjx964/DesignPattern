package Iterator;

public class BookIterator implements Iterator {
    private BookAggregate aggregate;
    private int currentIndex = 0; // 和你截图里的变量名对应

    public BookIterator(BookAggregate aggregate) {
        this.aggregate = aggregate;
    }

    @Override
    public boolean hasNext() {
        return currentIndex < aggregate.getBooks().size();
    }

    @Override
    public Object next() {
        if (hasNext()) {
            return aggregate.getBooks().get(currentIndex++);
        }
        return null;
    }
}
