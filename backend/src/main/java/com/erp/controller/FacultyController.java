package com.erp.controller;
import com.erp.entity.Faculty;
import com.erp.repository.FacultyRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/faculty")
public class FacultyController {
    private final FacultyRepository repo;
    public FacultyController(FacultyRepository repo){this.repo=repo;}
    @GetMapping public List<Faculty> all(){return repo.findAll();}
    @GetMapping("/{id}") public Faculty one(@PathVariable long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Faculty create(@Valid @RequestBody Faculty f){f.setId(null);return repo.save(f);}
    @PutMapping("/{id}") public Faculty update(@PathVariable long id,@Valid @RequestBody Faculty f){one(id);f.setId(id);return repo.save(f);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id){repo.delete(one(id));}
}
