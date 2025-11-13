package org.example.librarymanagementsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Long id;

    @NotNull(message = "Username must not be null")
    @Size(min = 6, max = 50, message = "Username must be between 6 and 50 characters")
    @Column(unique = true, nullable = false)
    private String username;

    @NotNull(message = "Password must not be null")
    private String password;

    @Email(message = "Email should be valid")
    @NotNull(message = "Email must not be null")
    private String email;

    private String phone;
    private String address;

    @NotNull(message = "Role must not be null")
    private String role;

    @OneToMany(mappedBy = "user")
    private List<Loan> loans;
}
