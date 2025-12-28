package com.examly.springapp.controller;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.JobPosition;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {

    private Map<Integer, JobPosition> store = new HashMap<>();
    private int idCounter = 1;

    @PostMapping
    public ResponseEntity<JobPosition> addJobPosition(@RequestBody JobPosition jobPosition) {
        jobPosition.setJobPositionId(idCounter++);
        store.put(jobPosition.getJobPositionId(), jobPosition);
        return new ResponseEntity<>(jobPosition, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JobPosition>> getAll() {
        return ResponseEntity.ok(new ArrayList<>(store.values()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPosition> getById(@PathVariable int id) {
        return ResponseEntity.ok(store.get(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> update(
            @PathVariable int id,
            @RequestBody JobPosition updated) {

        JobPosition existing = store.get(id);
        existing.setPositionTitle(updated.getPositionTitle());
        existing.setDescription(updated.getDescription());
        existing.setLocation(updated.getLocation());
        existing.setExperienceRequired(updated.getExperienceRequired());
        existing.setOpenings(updated.getOpenings());

        return ResponseEntity.ok(existing);
    }

    // ✅ DAY-11 SEARCH
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<JobPosition>> search(@PathVariable String keyword) {

        List<JobPosition> result = store.values()
                .stream()
                .filter(j -> j.getPositionTitle() != null &&
                             j.getPositionTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }
}
