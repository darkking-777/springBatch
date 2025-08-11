package com.darkking.config;

import com.darkking.service.StudentSvc;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

@Component
public class SimpleTasklet implements Tasklet {

    private StudentSvc studentSvc;

    public SimpleTasklet(StudentSvc studentSvc)
    {
        this.studentSvc = studentSvc;
    }

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) {
        System.out.println("Executing SimpleTasklet - This is where your logic goes.");
        studentSvc.saveStudent();
        return RepeatStatus.FINISHED;
    }
}
