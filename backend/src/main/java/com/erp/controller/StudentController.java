package com.erp.controller;
import com.erp.entity.Student;
import com.erp.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentRepository repo;
    public StudentController(StudentRepository repo){this.repo=repo;}
    @GetMapping public List<Student> all(){return repo.findAll();}
    @GetMapping("/{id}") public Student one(@PathVariable long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Student create(@Valid @RequestBody Student s){s.setId(null);return repo.save(s);}
    @PutMapping("/{id}") public Student update(@PathVariable long id,@Valid @RequestBody Student s){one(id);s.setId(id);return repo.save(s);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id){repo.delete(one(id));}
}
