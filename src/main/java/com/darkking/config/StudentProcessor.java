package com.darkking.config;

import com.darkking.entity.Student;
import com.darkking.repo.StudentRepo;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StudentProcessor implements ItemProcessor<Student, Student> {

    @Autowired
    StudentRepo studentRepo;

    @Override
    public Student process(Student student) throws Exception {
        System.out.println("Processing student: " + student.getName());

        // Add processing indicator
        student.setName("PROCESSED - " + student.getName());
        studentRepo.save(student);
        return student;
    }
}

