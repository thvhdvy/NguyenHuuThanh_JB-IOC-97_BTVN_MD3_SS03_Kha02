package com.example.course_management.services;


import com.example.course_management.models.Course;
import com.example.course_management.models.Enrollment;
import com.example.course_management.repositories.CourseRepository;
import com.example.course_management.repositories.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public EnrollmentService(EnrollmentRepository enrollmentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
    }

    public List<Enrollment> getAllEnrollments(){
        return enrollmentRepository.findAll();
    }

    public Enrollment getEnrollmentById(int id){
        return enrollmentRepository.findById(id);
    }

    public Enrollment createEnrollment(Enrollment enrollment){
        // check trung id
        Enrollment existingEnrollment = enrollmentRepository.findById(enrollment.getId());
        if (existingEnrollment != null)
        {
            return null;
        }

        // check courseId
        Course course = courseRepository.findById(enrollment.getCourseId());
        if (course == null)
        {
            return null;
        }
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    public Enrollment updateEnrollment(int id, Enrollment enrollment){
        return enrollmentRepository.update(id, enrollment);
    }

    public boolean deleteCourse(int id){
        return enrollmentRepository.deleteById(id);
    }
}
