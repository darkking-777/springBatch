package com.darkking;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

@SpringBootApplication
@EnableBatchProcessing
public class BatchApplication implements CommandLineRunner {

	@Autowired
	private JobLauncher jobLauncher;

	@Autowired
	private BatchConfig batchConfig; // Assuming this is where your jobs are defined

	public static void main(String[] args) {
		SpringApplication.run(BatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		if (args.length == 0) {
			System.out.println("Please provide a job name as an argument.");
			return;
		}

		String jobName = args[0];
		Job job = batchConfig.getMfMasterJob(); // A method you'll create in BatchConfig

		if (job == null) {
			System.out.println("No job found with name: " + jobName);
			return;
		}

		JobParameters jobParameters = new JobParametersBuilder()
				.addLong("time", System.currentTimeMillis()) // Unique run
				.toJobParameters();

		jobLauncher.run(job, jobParameters);
	}

	@Bean
	public CommandLineRunner printDataSourceInfo(@Qualifier("batchDataSource") DataSource ds) {
		return args -> {
			try (Connection con = ds.getConnection()) {
				System.out.println("Connected to: " + con.getMetaData().getURL());
				try (Statement stmt = con.createStatement()) {
					try (ResultSet rs = stmt.executeQuery("SHOW search_path")) {
						if (rs.next()) {
							System.out.println("Current search_path: " + rs.getString(1));
						}
					}
				}
			} catch (Exception e) {
				System.err.println("Error while fetching datasource info: " + e.getMessage());
				e.printStackTrace();
			}
		};
	}

}
