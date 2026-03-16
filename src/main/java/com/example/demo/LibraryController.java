package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1 welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // 2 count
    @GetMapping("/count")
    public int count() {
        return 100;
    }

    // 3 price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4 list of books
    @GetMapping("/books")
    public List<String> books() {

        List<String> list = new ArrayList<>();

        list.add("Java Programming");
        list.add("Spring Boot Guide");
        list.add("Data Structures");

        return list;
    }

    // 5 book by id
    @GetMapping("/books/{id}")
    public String bookById(@PathVariable int id) {

        return "Book Details for ID: " + id;
    }

    // 6 search book
    @GetMapping("/search")
    public String search(@RequestParam String title) {

        return "Searching book with title: " + title;
    }

    // 7 author
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {

        return "Books written by author: " + name;
    }

    // 8 add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {

        bookList.add(book);
        return "Book Added Successfully";
    }

    // 9 view books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {

        return bookList;
    }

}