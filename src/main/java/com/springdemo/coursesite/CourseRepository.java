package com.springdemo.coursesite;

import org.springframework.stereotype.Repository;

import java.util.concurrent.ConcurrentHashMap;
import java.util.*;

@Repository
public class CourseRepository {
    private Map<Integer,Course> courseList=new ConcurrentHashMap<>(Map.of(1,new Course(1,"SpringBoot",40),2,new Course(2,"Java",29),3,new Course(3,"SQL",20)));

    public Collection<Course> findAll(){
        return courseList.values();
    }
    public Course saveCourse(Course course){
        courseList.put(course.getCourseId(),course);
        return course;

    }
    public boolean removeCourse(int id){
        return courseList.remove(id)!=null;
    }
    public Course findById(int id){
        return courseList.get(id);
    }
    public boolean existsById(int id){
        return courseList.containsKey(id);
    }


}
