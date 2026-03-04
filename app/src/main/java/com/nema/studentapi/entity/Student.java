package com.nema.studentapi.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message = "firstName is required")
    @Column(nullable = false, length = 100)
    private String firstName;

    @NotBlank(message = "lastName is required")
    @Column(nullable = false, length = 100)
    private String lastName;

    @Email(message = "email must be valid")
    @NotBlank(message = "email is required")
    @Column(nullable = false, unique = true, length = 150)
    private String email;
}