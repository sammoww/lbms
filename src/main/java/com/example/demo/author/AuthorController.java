package com.example.demo.author;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController {
    private final AuthorService authorService;

    AuthorController(AuthorService authorService){
        this.authorService = authorService;
    }

    @GetMapping("/getAuthor/{id}")
    public Author readAuthor(@PathVariable Integer id){
        return authorService.readAuthor(id);
    }

    @GetMapping("/getAuthors")
    public List<Author> getAuthors(){
        return authorService.readAuthors();
    }

    @PutMapping("/createAuthor")
    public Author createAuthor(@RequestBody Author author){
        return authorService.createAuthor(author);
    }

    @PostMapping("/updateAuthor/{id}")
    public ResponseEntity<String> updateAuthor(@PathVariable Integer id, @RequestBody Author author){
        return authorService.updateAuthor(id,author);
    }

    @DeleteMapping("/deleteAuthor/{id}")
    public ResponseEntity<String> deleteAuthor(@PathVariable Integer id){
        return authorService.deleteAuthor(id);
    }
}
