package com.examly.springapp.controller;

import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {

    private List<String> list = new ArrayList<>();

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody(required = false) String body) {
        if (body == null) {
            return ResponseEntity.badRequest().build();
        }
        list.add(body);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<String>> getAll() {
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getById(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Job application not found");
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id) {}

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {}
}
