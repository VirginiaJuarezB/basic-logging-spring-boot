package com.example.block3_logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class Block3LoggingApplication implements CommandLineRunner {

	public Logger logger = LoggerFactory.getLogger(Block3LoggingApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(Block3LoggingApplication.class, args);}

	@Override
	public void run(String... args) throws Exception {

		logger.warn("WARN message");
		logger.error("ERROR message");
	}
}
