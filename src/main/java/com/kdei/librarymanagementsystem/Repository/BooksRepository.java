package com.kdei.librarymanagementsystem.Repository;

import com.kdei.librarymanagementsystem.model.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BooksRepository extends JpaRepository<Books, Integer> {
}
