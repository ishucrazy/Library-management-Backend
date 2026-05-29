package library.management.library_be.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import library.management.library_be.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

}
