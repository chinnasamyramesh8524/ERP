package com.erp.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
@Entity
@Table(name="attendance")
public class Attendance {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotNull private Long studentId;
    @NotNull private LocalDate attendanceDate;
    @NotBlank private String status;
    public Attendance() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getStudentId(){return studentId;} public void setStudentId(Long studentId){this.studentId=studentId;}
    public LocalDate getAttendanceDate(){return attendanceDate;} public void setAttendanceDate(LocalDate attendanceDate){this.attendanceDate=attendanceDate;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
}
