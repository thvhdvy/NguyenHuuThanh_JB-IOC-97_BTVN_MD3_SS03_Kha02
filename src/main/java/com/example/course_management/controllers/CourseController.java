package com.example.course_management.controllers;

import com.example.course_management.models.Course;
import com.example.course_management.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<Course>> findAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> findCourseById(@PathVariable int id){
        Course course = courseService.getCourseById(id);
        if(course == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(course, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody Course course){
        Course newCourse = courseService.createCourse(course);
        if(newCourse == null){
            return new ResponseEntity<>("Course ID da ton tai !",HttpStatus.CONFLICT);
        }
        return new ResponseEntity<>(newCourse, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id, @RequestBody Course course){
        Course updatedCourse = courseService.updateCourse(id, course);
        if(updatedCourse == null){
            return new ResponseEntity<>("Course khong ton tai !",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(updatedCourse, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id){
        boolean deleted = courseService.deleteCourse(id);
        if(deleted){
            return new ResponseEntity<>("Xoa thanh cong !",HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>("Khong tim thay course !", HttpStatus.NOT_FOUND);
    }

}

