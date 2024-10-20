package com.example.demo.author;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AuthorService {
    Author createAuthor(Author author);
    ResponseEntity<String> deleteAuthor(Integer id);
    Author readAuthor(Integer id);
    List<Author> readAuthors();
    ResponseEntity<String>  updateAuthor(Integer id,Author author);
}
