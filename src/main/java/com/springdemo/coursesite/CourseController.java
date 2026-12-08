package com.springdemo.coursesite;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/course")
public class CourseController {
    private final CourseService service;
    @Autowired
    public CourseController(CourseService service){
        this.service=service;
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable int id){
        Course c=service.getCourseById(id);
        if(c==null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID not Found");
        return ResponseEntity.ok().body(c);
    }
    @GetMapping("/all")
    public ResponseEntity<?> getAllCourses(){
        return ResponseEntity.ok().body(service.getAllCourses());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody Course course){
        Course c=service.addCourse(course);
        if(c==null) return ResponseEntity.status(HttpStatus.CONFLICT).body("ID already exists");
        return ResponseEntity.status(HttpStatus.CREATED).body(c);
    }
    @GetMapping("/filter")
    public ResponseEntity<?> filterByName(@RequestParam(required = false) String name){
        return ResponseEntity.ok().body(service.filterByName(name));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateFullCourse(@PathVariable int id,@RequestBody Course course){
        Course c=service.updateFullCourse(id,course);
        if(c==null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID not found");
        return ResponseEntity.ok().body(c);
    }
    @PatchMapping("/update/{id}")
    public ResponseEntity<?> updatePartialCourse(@PathVariable int id,@RequestBody Course course){
        Course c=service.updatePartialCourse(id,course);
        if(c==null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID not found");
        return ResponseEntity.ok().body(c);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteById(@PathVariable int id){
        boolean c=service.deleteCourse(id);
        if(c) return ResponseEntity.ok().body("Successfully deleted");
        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID not found");
    }

}
