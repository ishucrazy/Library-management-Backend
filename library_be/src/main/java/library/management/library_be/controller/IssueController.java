package library.management.library_be.controller;

import library.management.library_be.model.Issue;
import library.management.library_be.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "http://localhost:5173")

public class IssueController {
    @Autowired
    private IssueService issueService;

    @PostMapping("/issue")
    public ResponseEntity<Issue> issueBook(@RequestBody Issue issue) {
        try {
            Issue newIssue = issueService.issueBook(issue);
            return 
             ResponseEntity.status(HttpStatus.CREATED).body(newIssue);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

    }

    @PutMapping("return/{issueId}")
    public ResponseEntity<Issue> returnBook(@PathVariable Long issueId) {
        try {
            Issue returnedIssue = issueService.returnBook(issueId);
            return ResponseEntity.status(HttpStatus.OK).body(returnedIssue);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @GetMapping
    public ResponseEntity<List<Issue>> getAllIssues() {
        List<Issue> issues = issueService.getAllIssues();
        return ResponseEntity.status(HttpStatus.OK).body(issues);
    }

}
