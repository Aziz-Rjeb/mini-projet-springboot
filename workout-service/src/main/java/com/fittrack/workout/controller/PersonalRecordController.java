package com.fittrack.workout.controller;

import com.fittrack.workout.entity.PersonalRecord;
import com.fittrack.workout.service.PersonalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for personal record operations
 */
@RestController
@RequestMapping("/api/records")
public class PersonalRecordController {

    @Autowired
    private PersonalRecordService personalRecordService;

    /**
     * Get personal records by user ID
     * GET /api/records/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PersonalRecord>> getPersonalRecordsByUser(@PathVariable String userId) {
        List<PersonalRecord> records = personalRecordService.getPersonalRecordsByUserId(userId);
        return ResponseEntity.ok(records);
    }

    /**
     * Get all personal records
     * GET /api/records
     */
    @GetMapping
    public ResponseEntity<List<PersonalRecord>> getAllPersonalRecords() {
        List<PersonalRecord> records = personalRecordService.getAllPersonalRecords();
        return ResponseEntity.ok(records);
    }
}

