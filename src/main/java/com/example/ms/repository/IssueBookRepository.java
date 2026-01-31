package com.example.ms.repository;

import com.example.ms.model.IssueBook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueBookRepository extends JpaRepository<IssueBook, Long> {
}
