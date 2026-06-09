package com.example.course_management.services;


import com.example.course_management.models.Instructor;
import com.example.course_management.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {
    private final InstructorRepository instructorRepository;

    @Autowired
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public List<Instructor> getAllInstructors(){
        return instructorRepository.findAll();
    }

    public Instructor getInstructorById(int id){
        return instructorRepository.findById(id);
    }

    public Instructor createInstructor(Instructor instructor){
        Instructor existingInstructor = instructorRepository.findById(instructor.getId());
        if(existingInstructor != null){
            return null;
        }
        instructorRepository.save(instructor);
        return instructor;
    }

    public Instructor updateInstructor(int id, Instructor instructor){
        return instructorRepository.update(id, instructor);
    }

    public boolean deleteInstructor(int id){
        return instructorRepository.deleteById(id);
    }
}
