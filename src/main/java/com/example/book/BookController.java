package com.example.book;

import java.util.ArrayList;
import java.util.List;

import com.example.book.Book;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;

@RestController
@RequestMapping("/books")
public class BookController {

    private final List<Book> books = new ArrayList<>();

    public BookController() {
        books.add(new Book(1L, "1984", "George Orwell"));
        books.add(new Book(2L, "To Kill a Mockingbird", "Harper Lee"));
    }

    @GetMapping("/{id}")
    public EntityModel<Book> getBookById(@PathVariable Long id) {
        Book book = books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Book not found"));

        return EntityModel.of(book,
                linkTo(methodOn(BookController.class).getBookById(id)).withSelfRel(),
                linkTo(methodOn(BookController.class).getAllBooks()).withRel("all-books"));
        
    // WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(BookController.class).getBookById(id)).withSelfRel()
        
    //        methodOn(BookController.class).getBookById(id):
    //        methodOn(BookController.class) creates a proxy for the BookController class.
    //.getBookById(id) simulates a call to the getBookById method with the given id. This is used to determine the URL for this method dynamically.
    
        //        linkTo(...): generates a Link object pointing to the URL of the method specified in methodOn.
    //.withSelfRel(): adds a "self" relation (rel) to the generated link, indicating that the link refers to the current resource.
    }
    
    @GetMapping
    public List<EntityModel<Book>> getAllBooks() {
        List<EntityModel<Book>> bookModels = new ArrayList<>();
        for (Book book : books) {
            bookModels.add(EntityModel.of(book,
                    linkTo(methodOn(BookController.class).getBookById(book.getId())).withSelfRel()));
        }
        return bookModels;
    }
    
    // Response of /books
//    [
//    {
//        "id": 1,
//            "title": "1984",
//            "author": "George Orwell",
//            "links": [
//        {
//            "rel": "self",
//                "href": "http://localhost:8080/books/1"
//        }
//		]
//    },
//    {
//        "id": 2,
//            "title": "To Kill a Mockingbird",
//            "author": "Harper Lee",
//            "links": [
//        {
//            "rel": "self",
//                "href": "http://localhost:8080/books/2"
//        }
//		]
//    }
//]

    // Response of /books/2
//    {
//        "_links": {
//        "self": {
//            "href": "http://localhost:8080/books/2"
//        },
//        "all-books": {
//            "href": "http://localhost:8080/books"
//        }
//    },
//        "id": 2,
//            "title": "To Kill a Mockingbird",
//            "author": "Harper Lee"
//    }
    

// I am getting this error using this way- Book extends EntityModel<Book>
// Could not write JSON
    
//    @GetMapping("/{id}")
//    public Book getBookById(@PathVariable Long id) {
//        Book book = books.stream()
//                .filter(b -> b.getId().equals(id))
//                .findFirst()
//                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Book not found"));
//
//        book.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(BookController.class).getBookById(id)).withSelfRel());
//        book.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(BookController.class).getAllBooks()).withRel("all-books"));
//        return book;
//    }
//
//    @GetMapping
//    public List<Book> getAllBooks() {
//        for (Book book : books) {
//            book.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(BookController.class).getBookById(book.getId())).withSelfRel());
//        }
//        return books;
//    }
    
}