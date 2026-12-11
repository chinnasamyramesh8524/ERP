package com.erp.controller;

import com.erp.entity.Faculty;
import com.erp.repository.FacultyRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FacultyControllerTest {
    @Mock FacultyRepository repo;

    @Test
    void createClearsIdAndSavesFaculty() {
        Faculty faculty = new Faculty();
        faculty.setId(7L);
        faculty.setName("Grace");
        when(repo.save(faculty)).thenReturn(faculty);

        Faculty result = new FacultyController(repo).create(faculty);

        assertNull(faculty.getId());
        assertSame(faculty, result);
        verify(repo).save(faculty);
    }

    @Test
    void updateSetsRequestedIdBeforeSaving() {
        Faculty existing = new Faculty();
        existing.setId(3L);
        Faculty update = new Faculty();
        update.setName("Grace");
        when(repo.findById(3L)).thenReturn(Optional.of(existing));
        when(repo.save(update)).thenReturn(update);

        Faculty result = new FacultyController(repo).update(3L, update);

        assertEquals(3L, update.getId());
        assertSame(update, result);
        verify(repo).save(update);
    }
}
