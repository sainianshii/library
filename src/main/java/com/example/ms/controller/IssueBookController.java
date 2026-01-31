package com.example.ms.controller;

import com.example.ms.model.Book;
import com.example.ms.model.IssueBook;
import com.example.ms.model.Student;
import com.example.ms.repository.BookRepository;
import com.example.ms.repository.IssueBookRepository;
import com.example.ms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/issues")
public class IssueBookController {

    @Autowired
    private IssueBookRepository issueBookRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private StudentRepository studentRepository;

    // Issue List Page
    @GetMapping
    public String issueList(Model model) {
        model.addAttribute("issues", issueBookRepository.findAll());
        return "issues";
    }

    // Issue Book Form
    @GetMapping("/add")
    public String issueForm(Model model) {
        model.addAttribute("issueBook", new IssueBook());
        model.addAttribute("books", bookRepository.findAll());
        model.addAttribute("students", studentRepository.findAll());
        return "issue_add";
    }

    // Save Issued Book
    @PostMapping("/save")
public String saveIssue(
        @RequestParam Long studentId,
        @RequestParam Long bookId
) {
    IssueBook issueBook = new IssueBook();

    Student student = studentRepository.findById(studentId).orElse(null);
    Book book = bookRepository.findById(bookId).orElse(null);

    issueBook.setStudent(student);
    issueBook.setBook(book);
    issueBook.setIssueDate(LocalDate.now());
    issueBook.setReturned(false);
    issueBook.setReturnDate(null);

    issueBookRepository.save(issueBook);
    return "redirect:/issues";
}



    //  Return Book
    @GetMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {

        IssueBook issue = issueBookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid issue id"));

        issue.setReturned(true);
        issue.setReturnDate(LocalDate.now());
        issueBookRepository.save(issue);

        return "redirect:/issues";
    }
}
