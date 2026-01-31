package com.example.ms.controller;

import com.example.ms.model.Book;
import com.example.ms.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    // Show all books
    @GetMapping("/books")
    public String getBooks(Model model) {
        List<Book> books = bookRepository.findAll();
        model.addAttribute("books", books);
        return "books"; // templates/books.html
    }

    // Show add book form
    @GetMapping("/books/add")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add_book"; // templates/add_book.html
    }

    // Save new book
    @PostMapping("/books/save")
    public String saveBook(@ModelAttribute("book") Book book) {
        bookRepository.save(book);
        return "redirect:/books";
    }
 // Edit book form
@GetMapping("/books/edit/{id}")
public String editBookForm(@PathVariable("id") Long id, Model model) {
    Book book = bookRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
    model.addAttribute("book", book);
    return "edit_book"; // templates/edit_book.html
}

// Update book
@PostMapping("/books/update/{id}")
public String updateBook(@PathVariable("id") Long id, @ModelAttribute("book") Book book) {
    Book existingBook = bookRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
    existingBook.setTitle(book.getTitle());
    existingBook.setAuthor(book.getAuthor());
    existingBook.setIsbn(book.getIsbn());
    bookRepository.save(existingBook);
    return "redirect:/books";
}

// Delete book
@GetMapping("/books/delete/{id}")
public String deleteBook(@PathVariable("id") Long id) {
    Book book = bookRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
    bookRepository.delete(book);
    return "redirect:/books";
}
 @GetMapping("/")
public String home() {
    return "index";
}

@GetMapping("/login")
public String loginPage() {
    return "login";
}


// Hard-coded admin credentials
private final String ADMIN_USERNAME = "admin";
private final String ADMIN_PASSWORD = "admin123";

@PostMapping("/login")
public String login(@RequestParam String username,
                    @RequestParam String password,
                    Model model) {

    if(username.equals(ADMIN_USERNAME) && password.equals(ADMIN_PASSWORD)) {
        return "redirect:/dashboard"; // Login successful, go to dashboard
    } else {
        model.addAttribute("error", "Invalid username or password");
        return "login"; // Back to login page with error
    }
}

@GetMapping("/dashboard")
public String dashboard() {
    return "dashboard";
}

@GetMapping("/logout")
public String logout() {
    return "redirect:/login";
}

    
}

