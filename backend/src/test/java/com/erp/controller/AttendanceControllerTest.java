package com.erp.controller;

import com.erp.entity.Attendance;
import com.erp.repository.AttendanceRepository;
import com.erp.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AttendanceControllerTest {
    @Mock AttendanceRepository attendanceRepo;
    @Mock StudentRepository studentRepo;

    @Test
    void createRejectsUnknownStudent() {
        Attendance attendance = attendanceFor(55L, "PRESENT");
        when(studentRepo.existsById(55L)).thenReturn(false);

        assertThrows(ResponseStatusException.class,
                () -> new AttendanceController(attendanceRepo, studentRepo).create(attendance));
        verify(attendanceRepo, never()).save(any(Attendance.class));
    }

    @Test
    void createSavesAttendanceForExistingStudent() {
        Attendance attendance = attendanceFor(12L, "PRESENT");
        attendance.setId(8L);
        when(studentRepo.existsById(12L)).thenReturn(true);
        when(attendanceRepo.save(attendance)).thenReturn(attendance);

        Attendance result = new AttendanceController(attendanceRepo, studentRepo).create(attendance);

        assertNull(attendance.getId());
        assertSame(attendance, result);
        verify(attendanceRepo).save(attendance);
    }

    @Test
    void reportCalculatesPresentPercentage() {
        Attendance present = attendanceFor(1L, "PRESENT");
        Attendance absent = attendanceFor(1L, "ABSENT");
        when(attendanceRepo.findAll()).thenReturn(List.of(present, absent));

        List<Map<String, Object>> result = new AttendanceController(attendanceRepo, studentRepo).report();

        assertEquals(1L, result.get(0).get("studentId"));
        assertEquals(2L, result.get(0).get("total"));
        assertEquals(1L, result.get(0).get("present"));
        assertEquals(50.0, result.get(0).get("percentage"));
    }

    private Attendance attendanceFor(Long studentId, String status) {
        Attendance attendance = new Attendance();
        attendance.setStudentId(studentId);
        attendance.setAttendanceDate(LocalDate.of(2026, 12, 11));
        attendance.setStatus(status);
        return attendance;
    }
}
