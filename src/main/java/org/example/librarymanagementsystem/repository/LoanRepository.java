package org.example.librarymanagementsystem.repository;

import org.example.librarymanagementsystem.entity.Book;
import org.example.librarymanagementsystem.entity.Loan;
import org.example.librarymanagementsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    boolean existsByUserAndBooksContains(User user, Book book);

    long countByBooksContains(Book book);

    Optional<Loan> findById(Long loanId);
}
