package Behavioral.Iterator.iterators;

import Behavioral.Iterator.Book;
import Behavioral.Iterator.BookShelf;

public class BookIterator implements Iterator{
    private final BookShelf bookShelf;
    private int index;

    public BookIterator(BookShelf bookShelf) {
        this.bookShelf = bookShelf;
        this.index = 0;
    }

    @Override
    public boolean hasNext() {
        return index < bookShelf.getLength();
    }

    @Override
    public Object next() {
        Book book = bookShelf.getBookAt(index);
        index++;
        return book;
    }

}
