package com.erp.controller;

import com.erp.entity.Student;
import com.erp.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {
    @Mock StudentRepository repo;

    @Test
    void allReturnsRepositoryRecords() {
        Student student = new Student();
        student.setName("Ada");
        when(repo.findAll()).thenReturn(List.of(student));

        List<Student> result = new StudentController(repo).all();

        assertEquals(List.of(student), result);
        verify(repo).findAll();
    }

    @Test
    void oneThrowsWhenStudentDoesNotExist() {
        when(repo.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> new StudentController(repo).one(99L));
    }

    @Test
    void createClearsIdAndSavesStudent() {
        Student student = new Student();
        student.setId(42L);
        student.setName("Ada");
        when(repo.save(student)).thenReturn(student);

        Student result = new StudentController(repo).create(student);

        assertNull(student.getId());
        assertSame(student, result);
        verify(repo).save(student);
    }
}
