package com.ParallelStreams.service;

import com.ParallelStreams.model.Faculty;

public interface FacultyService {
    Faculty getFaculty(Long id);

    Faculty createFaculty(Faculty faculty);

    Faculty updateFaculty(Faculty faculty, Long id);

    void removeFaculty(Long id);

    String getLongestFacultyName();
}

