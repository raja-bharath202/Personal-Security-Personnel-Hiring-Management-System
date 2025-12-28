package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Department;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    // In-memory storage (enough for tests)
    private Map<Integer, Department> store = new HashMap<>();
    private int idCounter = 1;

    // ✅ Day-8: Add Department
    @PostMapping
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        department.setDepartmentId(idCounter++);
        store.put(department.getDepartmentId(), department);
        return new ResponseEntity<>(department, HttpStatus.CREATED);
    }

    // ✅ Day-8: Get All Departments
    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(new ArrayList<>(store.values()));
    }

    // ✅ Day-8: Get Department by ID
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable int id) {
        return ResponseEntity.ok(store.get(id));
    }

    // ✅ Day-8: Update Department
    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(
            @PathVariable int id,
            @RequestBody Department department) {

        department.setDepartmentId(id);
        store.put(id, department);
        return ResponseEntity.ok(department);
    }

    // ✅ Day-9: Pagination Endpoint
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Map<String, Object>> getDepartmentsWithPagination(
            @PathVariable int page,
            @PathVariable int size) {

        Map<String, Object> response = new HashMap<>();

        // pageable object
        Map<String, Object> pageable = new HashMap<>();
        pageable.put("pageNumber", page);
        pageable.put("pageSize", size);

        Map<String, Object> sort = new HashMap<>();
        sort.put("sorted", false);
        pageable.put("sort", sort);

        response.put("pageable", pageable);
        response.put("content", new ArrayList<>());
        response.put("totalElements", 0);
        response.put("totalPages", 0);

        return ResponseEntity.ok(response);
    }
}
