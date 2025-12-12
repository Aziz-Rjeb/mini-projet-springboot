package com.fittrack.workout.service;

import com.fittrack.workout.entity.PersonalRecord;
import com.fittrack.workout.repository.PersonalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for personal record operations
 */
@Service
public class PersonalRecordService {

    @Autowired
    private PersonalRecordRepository personalRecordRepository;

    /**
     * Get personal records by user ID
     */
    public List<PersonalRecord> getPersonalRecordsByUserId(String userId) {
        return personalRecordRepository.findByUserId(userId);
    }

    /**
     * Get all personal records
     */
    public List<PersonalRecord> getAllPersonalRecords() {
        return personalRecordRepository.findAll();
    }
}

