package library.management.library_be.service;

import library.management.library_be.model.Book;
import library.management.library_be.model.Issue;
import library.management.library_be.repository.IssueRepository;
import library.management.library_be.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class IssueService {

    @Autowired
    private IssueRepository issueRepository;
    @Autowired
    private BookRepository bookRepository;

    public Issue issueBook(Issue issue) {

        Book book = bookRepository.findById(issue.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));
        if (book.getQuantity() > 0) {
            book.setQuantity(book.getQuantity() - 1);
            bookRepository.save(book);
            issue.setIssueDate(LocalDate.now());
            issue.setDueDate(LocalDate.now().plusDays(14));
            return issueRepository.save(issue);
        } else {
            throw new RuntimeException("Book is not available");
        }
    }

    public Issue returnBook(Long issueId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        Book book = bookRepository.findById(issue.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setQuantity(book.getQuantity() + 1);
        bookRepository.save(book);

        issue.setReturnDate(LocalDate.now());
        return issueRepository.save(issue);

    }

    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

}
