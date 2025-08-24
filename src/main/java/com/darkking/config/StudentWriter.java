package com.darkking.config;

import com.darkking.entity.Student;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Component
public class StudentWriter implements ItemWriter<Student> {

    @Override
    public void write(Chunk<? extends Student> students) throws Exception {
        System.out.println("=== Writing " + students.size() + " students ===");
        for (Student student : students) {
            System.out.println("WRITTEN: " + student);
        }
        System.out.println("=== Batch complete ===");
    }
}