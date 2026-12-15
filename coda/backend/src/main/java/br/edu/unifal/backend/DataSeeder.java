package br.edu.unifal.backend;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CountryRepository countryRepo;
    private final AuthorRepository authorRepo;
    private final ThemeRepository themeRepo;
    private final BookRepository bookRepo;
    private final ReadingRepository readingRepo;
    private final JdbcTemplate jdbcTemplate;

    public DataSeeder(CountryRepository countryRepo, AuthorRepository authorRepo,
                      ThemeRepository themeRepo, BookRepository bookRepo,
                      ReadingRepository readingRepo, JdbcTemplate jdbcTemplate) {
        this.countryRepo = countryRepo;
        this.authorRepo = authorRepo;
        this.themeRepo = themeRepo;
        this.bookRepo = bookRepo;
        this.readingRepo = readingRepo;
        this.jdbcTemplate = jdbcTemplate;
    }

    public static class SeedPayload {
        public List<Country> countries;
        public List<Author> authors;
        public List<Theme> themes;
        public List<Book> books;
        public List<Reading> readings;
    }

    @Override
    public void run(String... args) throws Exception {
        if (bookRepo.count() == 0) {
            seedDatabase();
        }
    }

    public void seedDatabase() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = new ClassPathResource("seed.json").getInputStream()) {
            SeedPayload data = mapper.readValue(is, SeedPayload.class);

            if (data.countries != null) countryRepo.saveAll(data.countries);
            if (data.themes != null) themeRepo.saveAll(data.themes);

            if (data.authors != null) {
                for (Author a : data.authors) {
                    a.id = null; // Deixa o MySQL gerar os IDs sequenciais 1..101
                    authorRepo.save(a);
                }
            }
            if (data.books != null) {
                for (Book b : data.books) {
                    b.id = null; // Deixa o MySQL gerar os IDs sequenciais 1..143
                    bookRepo.save(b);
                }
            }
            if (data.readings != null) {
                for (Reading r : data.readings) {
                    r.id = null; // Deixa o MySQL gerar os IDs sequenciais 1..143
                    readingRepo.save(r);
                }
            }
            System.out.println(">>> Seed carregado com sucesso para o MySQL!");
        }
    }

    public void resetDatabase() throws Exception {
        jdbcTemplate.execute("SET FOREIGN_KEY_CHECKS = 0");
        jdbcTemplate.execute("TRUNCATE TABLE readings");
        jdbcTemplate.execute("TRUNCATE TABLE book_themes");
        jdbcTemplate.execute("TRUNCATE TABLE book_authors");
        jdbcTemplate.execute("TRUNCATE TABLE books");
        jdbcTemplate.execute("TRUNCATE TABLE authors");
        jdbcTemplate.execute("TRUNCATE TABLE themes");
        jdbcTemplate.execute("TRUNCATE TABLE countries");
        jdbcTemplate.execute("SET FOREIGN_KEY_CHECKS = 1");
        seedDatabase();
    }
}