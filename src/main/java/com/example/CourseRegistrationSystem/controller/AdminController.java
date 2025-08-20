package com.example.CourseRegistrationSystem.controller;

import com.example.CourseRegistrationSystem.model.Course;
import com.example.CourseRegistrationSystem.model.CourseRegistry;
import com.example.CourseRegistrationSystem.model.Users;
import com.example.CourseRegistrationSystem.service.CourseService;
import com.example.CourseRegistrationSystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/admin")

@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

    @Autowired
    CourseService courseService;

    @Autowired
    UserService service;

    @PostMapping("/add-user")
    public void addUser(@RequestBody Users user){
        service.addUser(user);
    }

    @PostMapping("/addcourses")
    public ResponseEntity<?> addCourses(@RequestPart Course course,
                                        @RequestPart MultipartFile imageFile){
        try{
            Course course1=courseService.addCourse(course,imageFile);
            return new ResponseEntity<>(course1, HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/courses-enrolled")
    public ResponseEntity<List<CourseRegistry>> enrolledStudents(){

        return new ResponseEntity<>(courseService.enrolledStudents(),HttpStatus.OK);
    }



}
