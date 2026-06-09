package com.example.course_management.repositories;

import com.example.course_management.models.Enrollment;
import com.example.course_management.models.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {
    private final List<Instructor> instructors;

    public InstructorRepository() {
        instructors = new ArrayList<>();

        instructors.add(new Instructor(1, "Nguyen Van A", "a@gmail.com"));
        instructors.add(new Instructor(2, "Nguyen Cao B", "b@gmail.com"));
        instructors.add(new Instructor(3, "Nguyen Thi C", "c@gmail.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Instructor findById(int id) {
        return instructors.stream().filter(course -> course.getId() == id).findFirst().orElse(null);
    }

    public Instructor save(Instructor instructor) {
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(int id, Instructor instructor) {
        Instructor updatedInstructor = findById(id);

        if (updatedInstructor == null) {
            return null;
        }

        updatedInstructor.setName(instructor.getName());
        updatedInstructor.setEmail(instructor.getEmail());

        return updatedInstructor;
    }

    public boolean deleteById(int id) {
        Instructor deletedInstructor = findById(id);
        if(deletedInstructor == null) {
            return false;
        }
        instructors.remove(deletedInstructor);
        return true;
    }
}

