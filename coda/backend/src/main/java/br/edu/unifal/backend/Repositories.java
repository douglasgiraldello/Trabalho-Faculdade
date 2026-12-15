package br.edu.unifal.backend;

import org.springframework.data.jpa.repository.JpaRepository;

interface CountryRepository extends JpaRepository<Country, Integer> {}
interface AuthorRepository extends JpaRepository<Author, Integer> {}
interface ThemeRepository extends JpaRepository<Theme, Integer> {}
interface BookRepository extends JpaRepository<Book, Integer> {}
interface ReadingRepository extends JpaRepository<Reading, Integer> {}