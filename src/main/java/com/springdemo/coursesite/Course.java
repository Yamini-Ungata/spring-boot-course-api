package com.springdemo.coursesite;

public class Course {
    private int courseId;
    private String courseName;
    private Integer duration;

    public Course(){}
    public Course(int courseId,String courseName,Integer duration){
        this.courseId=courseId;
        this.courseName=courseName;
        this.duration=duration;
    }

    public void setCourseId(int id){
        courseId=id;
    }
    public void setCourseName(String name){
        courseName=name;
    }
    public void setDuration(Integer d){
        duration=d;
    }
    public int getCourseId(){
        return courseId;
    }
    public String getCourseName(){
        return courseName;
    }
    public Integer getDuration(){
        return duration;
    }
}
