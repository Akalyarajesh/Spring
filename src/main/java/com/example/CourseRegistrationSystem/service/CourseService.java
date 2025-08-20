package com.example.CourseRegistrationSystem.service;

import com.example.CourseRegistrationSystem.model.Course;
import com.example.CourseRegistrationSystem.model.CourseRegistry;
import com.example.CourseRegistrationSystem.repository.CourseRegistryRepo;
import com.example.CourseRegistrationSystem.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;
    @Autowired
    CourseRegistryRepo courseRegistryRepo;

    public List<Course> availableCourses() {
      return courseRepo.findAll();
    }


    public Course addCourse(Course course, MultipartFile imageFile) throws IOException {
        course.setImageName(imageFile.getOriginalFilename());
        course.setImageType(imageFile.getContentType());
        course.setImageData(imageFile.getBytes());
        return courseRepo.save(course);

    }

    public List<CourseRegistry> enrolledStudents() {
      return courseRegistryRepo.findAll();
    }

    public  void enrollCourse(String name, String emailId, String courseName) {
        CourseRegistry courseRegistry=new CourseRegistry(name,emailId,courseName);
        courseRegistryRepo.save(courseRegistry);
    }

    public Course getCourseById(String courseId) {
        return courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));
    }


}

