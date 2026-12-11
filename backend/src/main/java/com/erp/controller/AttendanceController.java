package com.erp.controller;
import com.erp.entity.Attendance;
import com.erp.repository.AttendanceRepository;
import com.erp.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceRepository repo;
    private final StudentRepository students;
    public AttendanceController(AttendanceRepository repo, StudentRepository students){this.repo=repo;this.students=students;}
    @GetMapping public List<Attendance> all(){return repo.findAll();}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Attendance create(@Valid @RequestBody Attendance a){
        Long studentId=a.getStudentId();
        if(studentId==null || !students.existsById(studentId)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Student ID does not exist");
        a.setId(null); return repo.save(a);
    }
    @PutMapping("/{id}") public Attendance update(@PathVariable long id,@Valid @RequestBody Attendance a){
        if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        Long studentId=a.getStudentId();
        if(studentId==null || !students.existsById(studentId)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Student ID does not exist");
        a.setId(id); return repo.save(a);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id){repo.deleteById(id);}
    @GetMapping("/report")
    public List<Map<String,Object>> report(){
        Map<Long,List<Attendance>> grouped=repo.findAll().stream()
            .filter(a->a.getStudentId()!=null)
            .collect(Collectors.groupingBy(Attendance::getStudentId));
        return grouped.entrySet().stream().map(e->{
            long total=e.getValue().size();
            long present=e.getValue().stream().filter(a->"PRESENT".equalsIgnoreCase(a.getStatus())).count();
            Map<String,Object> row=new LinkedHashMap<>();
            row.put("studentId",e.getKey()); row.put("total",total); row.put("present",present);
            row.put("percentage", total==0?0:Math.round(present*1000.0/total)/10.0);
            return row;
        }).toList();
    }
}
