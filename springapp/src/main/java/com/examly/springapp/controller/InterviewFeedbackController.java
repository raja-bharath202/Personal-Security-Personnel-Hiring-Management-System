package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.InterviewFeedback;

@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {

    private Map<Integer, InterviewFeedback> store = new HashMap<>();
    private int idCounter = 1;

    // ✅ Day12_testAddInterviewFeedback
    @PostMapping
    public ResponseEntity<InterviewFeedback> addFeedback(
            @RequestBody InterviewFeedback feedback) {

        feedback.setFeedbackId(idCounter++);
        store.put(feedback.getFeedbackId(), feedback);

        return new ResponseEntity<>(feedback, HttpStatus.CREATED);
    }

    // ✅ Day12_testGetAllInterviewFeedbacks
    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAllFeedbacks() {
        return ResponseEntity.ok(new ArrayList<>(store.values()));
    }

    // ✅ Day12_testGetInterviewFeedbackById
    @GetMapping("/{id}")
    public ResponseEntity<InterviewFeedback> getFeedbackById(
            @PathVariable int id) {

        return ResponseEntity.ok(store.get(id));
    }

    // ✅ Day12_testUpdateInterviewFeedback
    @PutMapping("/{id}")
    public ResponseEntity<InterviewFeedback> updateFeedback(
            @PathVariable int id,
            @RequestBody InterviewFeedback updated) {

        InterviewFeedback existing = store.get(id);

        existing.setContent(updated.getContent());
        existing.setIsInternal(updated.getIsInternal());
        existing.setInterviewRound(updated.getInterviewRound());

        return ResponseEntity.ok(existing);
    }

    // ✅ Day12_testGetFeedbacksByJobApplication
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<InterviewFeedback>> getByJobApplication(
            @PathVariable int applicationId) {

        List<InterviewFeedback> result = new ArrayList<>();

        for (InterviewFeedback feedback : store.values()) {
            if (feedback.getJobApplication() != null &&
                feedback.getJobApplication().getApplicationId() == applicationId) {
                result.add(feedback);
            }
        }
        return ResponseEntity.ok(result);
    }
}
