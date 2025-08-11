package com.darkking.service;

import com.darkking.entity.Student;
import com.darkking.repo.StudentRepo;
import org.springframework.stereotype.Service;

@Service
public class StudentSvc {

    private final StudentRepo studentRepo;

    public StudentSvc(StudentRepo studentRepo)
    {
        this.studentRepo = studentRepo;
    }

    public void saveStudent()
    {
        System.out.println("Saving student in main DB");
        Student student = new Student();
        student.setId("8329");
        student.setName("Roshan Baig");
        studentRepo.save(student);
    }
}
