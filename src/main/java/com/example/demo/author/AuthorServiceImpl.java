package com.example.demo.author;

import com.example.demo.exception.EntityNotFoundException;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService{
    private AuthorRepo authorRepo;

    AuthorServiceImpl(AuthorRepo authorRepo){
        this.authorRepo = authorRepo;
    }
    @Override
    public Author createAuthor(Author author) {
        return authorRepo.save(author);
    }

    @Override
    public ResponseEntity<String> deleteAuthor(Integer id) {
        if (!authorRepo.existsById(id)) throw new EntityNotFoundException("Author with id: "+ id + " not found.");
        Author authorData = authorRepo.findById(id).get();
        authorRepo.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("User with the details has been deleted.\n" + authorData.toString());
    }

    @Override
    public Author readAuthor(Integer id) {
        return authorRepo.findById(id).orElseThrow();
    }

    @Override
    public List<Author> readAuthors() {
        return authorRepo.findAll();
    }

    @Override
    public ResponseEntity<String> updateAuthor(Integer id, Author author) {
        if(!authorRepo.existsById(id)) throw new EntityNotFoundException("Author with id: "+id+" has not been found.");
        Author updateAuthorEntity = authorRepo.findById(id).get();
        updateAuthorEntity.setName(author.getName());
        authorRepo.save(updateAuthorEntity);

        return ResponseEntity.status(HttpStatus.OK).body(
                "Author has been updated."+ "\n"
                +"Details of Author are:\n" +
                "AuthorId:"+ updateAuthorEntity.getId() +"\n"+
                "AuthorName:"+ updateAuthorEntity.getName() );

    }
}
