package com.example.onlinebookstoremanegmentsystem_demo.Repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.onlinebookstoremanegmentsystem_demo.Model.UserModel;

public interface UserRepository extends JpaRepository<UserModel, Long> {
}