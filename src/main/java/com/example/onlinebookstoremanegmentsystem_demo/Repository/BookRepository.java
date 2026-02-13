package com.example.onlinebookstoremanegmentsystem_demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}