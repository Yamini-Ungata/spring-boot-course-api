package com.springdemo.coursesite;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.*;

@Service
public class CourseService {
    private CourseRepository repository;

    @Autowired
    public CourseService(CourseRepository repository){
        this.repository=repository;
    }

    public Collection<Course> getAllCourses(){
        return repository.findAll();
    }
    public Course getCourseById(int id){
        if(repository.existsById(id)){
            return repository.findById(id);
        }
        return null;
    }
    public Course addCourse(Course course){
        if(repository.existsById(course.getCourseId())) return null;
        repository.saveCourse(course);
        return course;
    }
    public List<Course> filterByName(String name){
        if(name==null || name.isBlank()) return new ArrayList<>(repository.findAll());
        Collection<Course> list=repository.findAll();
        List<Course> res=new ArrayList<>();
        for(Course c:list){
            if(c.getCourseName().toLowerCase().contains(name.toLowerCase())) res.add(c);
        }
        return res;
    }
    public Course updateFullCourse(int id,Course course){
        if(!repository.existsById(id)) return null;
        repository.removeCourse(id);
        course.setCourseId(id);
        repository.saveCourse(course);
        return course;
    }
    public Course updatePartialCourse(int id,Course course){
        if(!repository.existsById(id)) return null;
        Course c=repository.findById((id));
        if(course.getCourseName()!=null && !course.getCourseName().isBlank())
        c.setCourseName(course.getCourseName());
        if(course.getDuration()!=null && course.getDuration()>0)
        c.setDuration(course.getDuration());
        repository.saveCourse(c);
        return c;
    }
    public boolean deleteCourse(int id){
        if(!repository.existsById(id)) return false;
        repository.removeCourse((id));
        return true;
    }
}
