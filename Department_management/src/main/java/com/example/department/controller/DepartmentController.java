package com.example.department.controller;

import com.example.department.model.Department;
import com.example.department.repository.DepartmentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentRepository repo;

    public DepartmentController(DepartmentRepository repo) {
        this.repo = repo;
    }

    // GET
    @GetMapping
    public List<Department> getAllDepartments() {
        return repo.findAll();
    }

    // POST
    @PostMapping
    public Department addDepartment(@RequestBody Department department) {
        return repo.save(department);
    }

    // PUT
    @PutMapping("/{id}")
    public Department updateDepartment(@PathVariable int id,
                                       @RequestBody Department updated) {

        Department department = repo.findById(id).orElseThrow();
        department.setName(updated.getName());
        department.setHead(updated.getHead());
        return repo.save(department);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable int id) {
        repo.deleteById(id);
    }
}
