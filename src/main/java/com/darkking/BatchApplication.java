package com.darkking;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

@SpringBootApplication
@EnableBatchProcessing
public class BatchApplication implements CommandLineRunner {

	@Autowired
	private JobLauncher jobLauncher;

	@Autowired
	private ApplicationContext context;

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

		String jobName = args[0].split("=")[1];
		Job job = getJobByJobName(jobName);

		if (job == null) {
			System.out.println("No job found with name: " + jobName);
			return;
		}

		JobParameters jobParameters = new JobParametersBuilder()
				.addLong("time", System.currentTimeMillis()) // Unique run
				.toJobParameters();

		jobLauncher.run(job, jobParameters);
	}

	private Job getJobByJobName(String jobName) {
		switch (jobName)
		{
			case "mfMasterJob":
				return batchConfig.getMfMasterJob();
			case "simpleJob":
				return batchConfig.getSimpleJob();
			default:
				return null;
		}
	}

	@Bean
	public CommandLineRunner dataSourceInfoPrinter() {
		return args -> {
			// Print primary DS info
			System.out.println("\n=== Primary DataSource Information ===");
			printDataSourceInfo(getPrimaryDataSource());

			// Print batch DS info if available
			try {
				DataSource batchDataSource = context.getBean("batchDataSource", DataSource.class);
				System.out.println("\n=== Batch DataSource Information ===");
				printDataSourceInfo(batchDataSource);

				// Additional batch-specific checks
				try (Connection con = batchDataSource.getConnection();
					 Statement stmt = con.createStatement();
					 ResultSet rs = stmt.executeQuery("SHOW search_path")) {
					if (rs.next()) {
						System.out.println("Current search_path: " + rs.getString(1));
					}
				}
			} catch (Exception e) {
				System.err.println("Batch DataSource not available: " + e.getMessage());
			}
		};
	}

	private DataSource getPrimaryDataSource() {
		return context.getBean(DataSource.class);
	}

	private void printDataSourceInfo(DataSource dataSource) throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			System.out.println("URL: " + conn.getMetaData().getURL());
			System.out.println("Username: " + conn.getMetaData().getUserName());
			System.out.println("Driver: " + conn.getMetaData().getDriverName());
			System.out.println("IsValid: " + conn.isValid(5));
		}
	}
}