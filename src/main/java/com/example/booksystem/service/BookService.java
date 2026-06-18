package com.example.booksystem.service;

import com.example.booksystem.model.Book;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


import java.io.BufferedReader;
import java.io.InputStreamReader;


@Service
public class BookService {

    public List<Book> getBooks() {

        List<Book> books = new ArrayList<>();

        try {
            ClassPathResource resource = new ClassPathResource("books_catalog.csv");
            BufferedReader br = new BufferedReader(new InputStreamReader(resource.getInputStream()));
            String line;
            br.readLine();
            while((line = br.readLine()) != null) {
                String data[] = line.split(",");
                Book book = new Book(Integer.parseInt(data[0]), data[1], data[2], data[3], data[4], Double.parseDouble(data[5]), Integer.parseInt(data[6]), Integer.parseInt(data[7]), data[8], data[9]);
                books.add(book);
            }
            br.close();
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        return books;
    }

    public Book getBookById(int id) {
        List<Book> books = getBooks();
        for(Book book : books) {
            if(book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public List<Book> getBookByAuthor(String authorName) {
        List<Book> books = getBooks();
        List<Book> result = new ArrayList<>();
        for(Book book : books) {
            if(book.getAuthorName().equals(authorName)) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> getBookByCategory(String category) {
        List<Book> books = getBooks();
        List<Book> answer = new ArrayList<>();
        for(Book book : books) {
            if(book.getCategory().equals(category)) {
                answer.add(book);
            }
        }
        return answer;
    }
}
