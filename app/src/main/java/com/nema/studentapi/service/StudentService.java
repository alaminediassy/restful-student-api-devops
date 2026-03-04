package com.nema.studentapi.service;

import com.nema.studentapi.entity.Student;
import com.nema.studentapi.exception.BadRequestException;
import com.nema.studentapi.exception.ResourceNotFoundException;
import com.nema.studentapi.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * List all students
     */
    public List<Student> list() {
        return studentRepository.findAll();
    }

    /**
     * Get a student by id
     */
    public Student get(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
    }

    /**
     * Create a new student
     */
    @Transactional
    public Student create(Student student) {
        normalizeEmail(student);

        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new BadRequestException("Email already used: " + student.getEmail());
        }

        try {
            return studentRepository.save(student);
        } catch (DataIntegrityViolationException ex) {
            throw new BadRequestException("Email already used: " + student.getEmail());
        }
    }

    /**
     * Update an existing student
     */
    @Transactional
    public Student update(Long id, Student payload) {
        Student existing = get(id);

        normalizeEmail(payload);
        String newEmail = payload.getEmail();

        if (studentRepository.existsByEmailAndIdNot(newEmail, id)) {
            throw new BadRequestException("Email already used: " + newEmail);
        }

        existing.setFirstName(payload.getFirstName());
        existing.setLastName(payload.getLastName());
        existing.setEmail(newEmail);

        try {
            return existing;
        } catch (DataIntegrityViolationException ex) {
            throw new BadRequestException("Email already used: " + newEmail);
        }
    }

    /**
     * Delete a student
     */
    @Transactional
    public void delete(Long id) {
        Student existing = get(id);
        studentRepository.delete(existing);
    }

    /**
     * Normalize email value for consistent uniqueness checks
     */
    private void normalizeEmail(Student student) {
        if (student == null || student.getEmail() == null) {
            return;
        }
        student.setEmail(student.getEmail().trim().toLowerCase());
    }
}