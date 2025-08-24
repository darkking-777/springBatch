package com.darkking;

import org.springframework.batch.core.Job;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class BatchConfig {

    @Qualifier("mfMasterJob")
    Job mfMasterJob;

    @Qualifier("simpleJob")
    Job simpleJob;

    public BatchConfig(Job mfMasterJob , Job simpleJob)
    {
        this.mfMasterJob = mfMasterJob;
        this.simpleJob = simpleJob;
    }

    public Job getMfMasterJob() {
        return mfMasterJob;
    }

    public Job getSimpleJob() {
        return simpleJob;
    }

}
