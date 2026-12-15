package br.edu.unifal.backend;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ApiController {

    private final CountryRepository countryRepo;
    private final AuthorRepository authorRepo;
    private final ThemeRepository themeRepo;
    private final BookRepository bookRepo;
    private final ReadingRepository readingRepo;
    private final DataSeeder dataSeeder;

    public ApiController(CountryRepository countryRepo, AuthorRepository authorRepo,
                         ThemeRepository themeRepo, BookRepository bookRepo,
                         ReadingRepository readingRepo, DataSeeder dataSeeder) {
        this.countryRepo = countryRepo;
        this.authorRepo = authorRepo;
        this.themeRepo = themeRepo;
        this.bookRepo = bookRepo;
        this.readingRepo = readingRepo;
        this.dataSeeder = dataSeeder;
    }

    @GetMapping("/data")
    public Map<String, Object> getAllData() {
        Map<String, Object> res = new HashMap<>();
        res.put("countries", countryRepo.findAll());
        res.put("authors", authorRepo.findAll());
        res.put("themes", themeRepo.findAll());
        res.put("books", bookRepo.findAll());
        res.put("readings", readingRepo.findAll());
        return res;
    }

    // --- LEITURAS ---
    @PostMapping("/readings")
    public Reading addReading(@RequestBody Reading reading) {
        reading.id = null;
        return readingRepo.save(reading);
    }

    @PutMapping("/readings/{id}")
    public Reading updateReading(@PathVariable Integer id, @RequestBody Reading updated) {
        Reading r = readingRepo.findById(id).orElseThrow();
        r.bookId = updated.bookId;
        r.status = updated.status;
        r.yearRead = updated.yearRead;
        r.grade = updated.grade;
        r.recommendedBy = updated.recommendedBy;
        r.priority = updated.priority;
        r.notes = updated.notes;
        return readingRepo.save(r);
    }

    @DeleteMapping("/readings/{id}")
    public void deleteReading(@PathVariable Integer id) {
        readingRepo.deleteById(id);
    }

    // --- LIVROS ---
    @PostMapping("/books")
    public Book addBook(@RequestBody Book book) {
        book.id = null;
        return bookRepo.save(book);
    }

    @PutMapping("/books/{id}")
    public Book updateBook(@PathVariable Integer id, @RequestBody Book updated) {
        Book b = bookRepo.findById(id).orElseThrow();
        b.title = updated.title;
        b.authorIds = updated.authorIds;
        b.themeIds = updated.themeIds;
        b.publicationYear = updated.publicationYear;
        b.form = updated.form;
        if (updated.mode != null) b.mode = updated.mode;
        if (updated.content != null) b.content = updated.content;
        return bookRepo.save(b);
    }

    @DeleteMapping("/books/{id}")
    public void deleteBook(@PathVariable Integer id) {
        bookRepo.deleteById(id);
    }

    // --- AUTORES ---
    @PostMapping("/authors")
    public Author addAuthor(@RequestBody Author author) {
        author.id = null;
        return authorRepo.save(author);
    }

    @PutMapping("/authors/{id}")
    public Author updateAuthor(@PathVariable Integer id, @RequestBody Author updated) {
        Author a = authorRepo.findById(id).orElseThrow();
        a.name = updated.name;
        a.countryId = updated.countryId;
        a.birthDate = updated.birthDate;
        if (updated.deathDate != null) a.deathDate = updated.deathDate;
        return authorRepo.save(a);
    }

    @DeleteMapping("/authors/{id}")
    public void deleteAuthor(@PathVariable Integer id) {
        authorRepo.deleteById(id);
    }

    // --- RESET ---
    @PostMapping("/reset")
    public void reset() throws Exception {
        dataSeeder.resetDatabase();
    }
}