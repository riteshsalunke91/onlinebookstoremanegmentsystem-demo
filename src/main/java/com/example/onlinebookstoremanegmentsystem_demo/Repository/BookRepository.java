package com.example.onlinebookstoremanegmentsystem_demo.Repository;


//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.awt.print.Book;
//
//
//public interface BookRepository extends JpaRepository<Book, Long> {
//}




import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.onlinebookstoremanegmentsystem_demo.Model.BookModel;

@Repository
public interface BookRepository extends JpaRepository<BookModel, Long> {

}