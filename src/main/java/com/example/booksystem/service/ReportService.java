package com.example.booksystem.service;

import com.example.booksystem.model.Book;
import org.springframework.stereotype.Service;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.List;

@Service
public class ReportService {

    private final BookService bookService;

    public ReportService(BookService bookService) {
        this.bookService = bookService;
    }

    public void generateReport() {

        List<Book> books = bookService.getBooks();

        double totalPrice = 0;
        double highestPrice = books.get(0).getPrice();
        double lowestPrice = books.get(0).getPrice();

        String highestBook = books.get(0).getBookName();
        String lowestBook = books.get(0).getBookName();

        int totalBookQuantity = 0;
        double totalBooksCost = 0;

        for (Book book : books) {
            totalPrice += book.getPrice();
            totalBookQuantity += book.getQuantity();
            totalBooksCost += book.getPrice() * book.getQuantity();

            if (book.getPrice() > highestPrice) { highestPrice = book.getPrice(); highestBook = book.getBookName(); }

            if (book.getPrice() < lowestPrice) { lowestPrice = book.getPrice(); lowestBook = book.getBookName(); }
        }

        double averagePrice = totalPrice / books.size();

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("report.txt"));

            bw.write("========== BOOK REPORT ==========");
            bw.newLine();
            bw.newLine();
            bw.write("Total Books : " + books.size());
            bw.newLine();
            bw.write("Average Price : " + averagePrice);
            bw.newLine();
            bw.write("Highest Price : " + highestPrice);
            bw.newLine();
            bw.write("Highest Price Book : " + highestBook);
            bw.newLine();
            bw.write("Lowest Price : " + lowestPrice);
            bw.newLine();
            bw.write("Lowest Price Book : " + lowestBook);
            bw.newLine();
            bw.write("Total Quantity : " + totalBookQuantity);
            bw.newLine();
            bw.write("Total Cost Of All Books : " + totalBooksCost);
            bw.newLine();
            bw.write("=================================");
            bw.newLine();

            bw.close();

            System.out.println("Report Generated Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}