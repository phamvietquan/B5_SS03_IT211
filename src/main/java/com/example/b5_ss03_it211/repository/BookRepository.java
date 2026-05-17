package com.example.b5_ss03_it211.repository;

import com.example.b5_ss03_it211.model.entity.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Repository
public class BookRepository {

    private final List<Book> store = new ArrayList<>();
    private final AtomicInteger idSequence = new AtomicInteger(1);

    public BookRepository() {
        store.add(new Book(idSequence.getAndIncrement(), "Đắc Nhân Tâm", "Dale Carnegie", 1936, true));
        store.add(new Book(idSequence.getAndIncrement(), "Nhà Giả Kim", "Paulo Coelho", 1988, true));
        store.add(new Book(idSequence.getAndIncrement(), "Dám Nghĩ Lớn", "David J. Schwartz", 1959, false));
    }

    public List<Book> findAll() {
        return new ArrayList<>(store);
    }

    public Optional<Book> findById(int id) {
        return store.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public List<Book> findByAuthor(String author) {
        return store.stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }

    public Book save(Book book) {
        book.setId(idSequence.getAndIncrement());
        store.add(book);
        return book;
    }

    public Optional<Book> update(int id, Book updated) {
        for (int i = 0; i < store.size(); i++) {
            if (store.get(i).getId().equals(id)) {
                updated.setId(id);
                store.set(i, updated);
                return Optional.of(updated);
            }
        }
        return Optional.empty();
    }

    public boolean deleteById(int id) {
        return store.removeIf(b -> b.getId().equals(id));
    }
}
