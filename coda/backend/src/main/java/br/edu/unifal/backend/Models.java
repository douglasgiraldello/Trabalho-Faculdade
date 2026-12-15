package br.edu.unifal.backend;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "countries")
class Country {
    @Id
    public Integer id;
    public String name;
}

@Entity
@Table(name = "authors")
class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;
    public String name;
    public Integer countryId;
    public String birthDate;
    public String deathDate;
}

@Entity
@Table(name = "themes")
class Theme {
    @Id
    public Integer id;
    public String name;
}

@Entity
@Table(name = "books")
class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;
    public String title;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "book_authors", joinColumns = @JoinColumn(name = "book_id"))
    @Column(name = "author_id")
    public List<Integer> authorIds = new ArrayList<>();

    public Integer publicationYear;
    public String form;
    public String mode;
    public String content;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "book_themes", joinColumns = @JoinColumn(name = "book_id"))
    @Column(name = "theme_id")
    public List<Integer> themeIds = new ArrayList<>();
}

@Entity
@Table(name = "readings")
class Reading {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;
    public Integer bookId;
    public String status;
    public Integer yearRead;
    public Double grade;
    public String recommendedBy;
    public Integer priority;

    @Column(columnDefinition = "TEXT")
    public String notes;
}