package com.example.course_management.repositories;

import com.example.course_management.models.Course;
import com.example.course_management.models.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {
    private final List<Enrollment> enrollments;

    public EnrollmentRepository() {
        enrollments = new ArrayList<>();
        enrollments.add(new Enrollment(1, "Hoc Sinh X", 3));
        enrollments.add(new Enrollment(2, "Hoc Sinh Y", 2));
        enrollments.add(new Enrollment(3, "Hoc Sinh Z", 1));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Enrollment findById(int id) {
        return enrollments.stream().filter(course -> course.getId() == id).findFirst().orElse(null);
    }

    public Enrollment save(Enrollment enrollment) {
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(int id, Enrollment enrollment) {
        Enrollment updatedEnrollment = findById(id);

        if (updatedEnrollment == null) {
            return null;
        }

        updatedEnrollment.setStudentName(enrollment.getStudentName());
        updatedEnrollment.setCourseId(enrollment.getCourseId());

        return updatedEnrollment;
    }

    public boolean deleteById(int id) {
        Enrollment deletedEnrollment = findById(id);
        if(deletedEnrollment == null) {
            return false;
        }
        enrollments.remove(deletedEnrollment);
        return true;
    }
}
