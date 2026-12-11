package com.erp.controller;
import com.erp.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final StudentRepository students; private final FacultyRepository faculty; private final AttendanceRepository attendance;
    public DashboardController(StudentRepository s,FacultyRepository f,AttendanceRepository a){students=s;faculty=f;attendance=a;}
    @GetMapping public Map<String,Long> summary(){
        long present=attendance.findAll().stream().filter(x->"PRESENT".equalsIgnoreCase(x.getStatus())).count();
        return Map.of("students",students.count(),"faculty",faculty.count(),"attendanceRecords",attendance.count(),"presentRecords",present);
    }
}
