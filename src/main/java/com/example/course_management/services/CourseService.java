package com.example.course_management.services;


import com.example.course_management.models.Course;
import com.example.course_management.models.Instructor;
import com.example.course_management.repositories.CourseRepository;
import com.example.course_management.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;


    @Autowired
    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    public Course getCourseById(int id){
        return courseRepository.findById(id);
    }

    public Course createCourse(Course course){
        // check id
        Course existingCourse = courseRepository.findById(course.getId());
        if(existingCourse != null){
            return null;
        }
        // check instructor
        Instructor instructor = instructorRepository.findById(course.getInstructorId());
        if(instructor == null){
            return null;
        }
        return courseRepository.save(course);
    }

    public Course updateCourse(int id, Course course){
        return courseRepository.update(id, course);
    }

    public boolean deleteCourse(int id){
        return courseRepository.deleteById(id);
    }
}
