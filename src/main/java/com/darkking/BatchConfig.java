package com.darkking;

import org.springframework.batch.core.Job;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class BatchConfig {

    @Qualifier("mfMasterJob")
    Job mfMasterJob;

    public BatchConfig(Job mfMasterJob)
    {
        this.mfMasterJob = mfMasterJob;
    }

    public Job getMfMasterJob() {
        return mfMasterJob;
    }
}
