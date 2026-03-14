package com.example.jvm_health_monitor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class JvmHealthMonitorApplication {

	public static void main(String[] args) {
		SpringApplication.run(JvmHealthMonitorApplication.class, args);
	}

}
