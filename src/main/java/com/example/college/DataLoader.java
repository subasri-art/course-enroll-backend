package com.example.college;

import com.example.college.model.Course;
import com.example.college.service.CourseService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CourseService courseService;

    public DataLoader(CourseService courseService) {
        this.courseService = courseService;
    }

    @Override
    public void run(String... args) throws Exception {

        if (courseService.getAllCourses().isEmpty()) {

            courseService.saveCourse(new Course("B.E Computer Science Engineering", 150, 22, 170, 75000));
            courseService.saveCourse(new Course("B.E Mechanical Engineering", 140, 30, 150, 65000));
            courseService.saveCourse(new Course("B.E Civil Engineering", 130, 28, 145, 60000));
            courseService.saveCourse(new Course("B.E Electrical & Electronics Engineering", 145, 25, 155, 70000));
            courseService.saveCourse(new Course("B.E Electronics & Communication Engineering", 148, 20, 160, 73000));

            courseService.saveCourse(new Course("B.Tech Artificial Intelligence & Data Science", 160, 15, 175, 80000));
            courseService.saveCourse(new Course("B.Tech Cyber Security", 155, 17, 172, 82000));
            courseService.saveCourse(new Course("B.Tech Biotechnology", 135, 35, 140, 81000));
            courseService.saveCourse(new Course("B.Tech Chemical Engineering", 132, 40, 138, 78000));

            courseService.saveCourse(new Course("B.E Aeronautical Engineering", 165, 16, 168, 90000));
            courseService.saveCourse(new Course("B.E Automobile Engineering", 142, 27, 148, 67000));
            courseService.saveCourse(new Course("B.E Mechatronics Engineering", 150, 19, 158, 72000));

            courseService.saveCourse(new Course("B.Tech Robotics & Automation", 158, 14, 173, 88000));
            courseService.saveCourse(new Course("B.Tech Cloud Computing", 150, 11, 168, 85000));
            courseService.saveCourse(new Course("B.Tech Internet of Things (IoT)", 145, 13, 155, 83000));
        }
    }
}