package com.erp.controller;

import com.erp.entity.Attendance;
import com.erp.repository.AttendanceRepository;
import com.erp.repository.FacultyRepository;
import com.erp.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DashboardControllerTest {
    @Mock StudentRepository studentRepo;
    @Mock FacultyRepository facultyRepo;
    @Mock AttendanceRepository attendanceRepo;

    @Test
    void summaryCountsEntitiesAndPresentRecords() {
        Attendance present = new Attendance();
        present.setStatus("PRESENT");
        Attendance absent = new Attendance();
        absent.setStatus("ABSENT");

        when(studentRepo.count()).thenReturn(10L);
        when(facultyRepo.count()).thenReturn(4L);
        when(attendanceRepo.count()).thenReturn(20L);
        when(attendanceRepo.findAll()).thenReturn(List.of(present, absent));

        Map<String, Long> result = new DashboardController(studentRepo, facultyRepo, attendanceRepo).summary();

        assertEquals(10L, result.get("students"));
        assertEquals(4L, result.get("faculty"));
        assertEquals(20L, result.get("attendanceRecords"));
        assertEquals(1L, result.get("presentRecords"));
    }
}
