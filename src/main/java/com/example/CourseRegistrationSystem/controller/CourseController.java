package com.example.CourseRegistrationSystem.controller;

import com.example.CourseRegistrationSystem.model.Course;
import com.example.CourseRegistrationSystem.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class CourseController {
    @Autowired
    CourseService courseService;

    @GetMapping("/courses")
    public ResponseEntity<List<Course>> availableCourses(){
          return new ResponseEntity<>(courseService.availableCourses(),HttpStatus.OK);
    }



    @GetMapping("/courses/{courseId}")
    public ResponseEntity<Course> getCourseById(@PathVariable String courseId) {
        Course course = courseService.getCourseById(courseId);
//        return courseService.getCourseById(courseId);

        if(course != null){
            return new ResponseEntity<> (course, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(course,HttpStatus.NOT_FOUND);
        }
    }



    @PostMapping("/courses/register")
    public String enrollCourse(@RequestParam("name") String name,
                              @RequestParam("emailId") String emailId,
                              @RequestParam("courseName") String courseName) {

        courseService.enrollCourse(name,emailId,courseName);
        return "Congratulation! " +name+ " Enrollement successfull for " +courseName;
    }

    @GetMapping("/courses/{courseId}/image")
    public ResponseEntity<byte[]> getImageByCourseId(@PathVariable String courseId){
        Course course = courseService.getCourseById(courseId);
        byte[] imageFile = course.getImageData();

        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(course.getImageType()))
                 .body(imageFile);
    }

    @GetMapping("/")
    public String home(){
        return "Home Page!";
    }


}
