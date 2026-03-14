package com.example.jvm_health_monitor.scheduler;

import com.example.jvm_health_monitor.service.HealthService;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component
public class HealthScheduler {

    private static final Logger log=LoggerFactory.getLogger(HealthScheduler.class);

    HealthService healthService=new HealthService();

    @Scheduled(fixedRate = 30000)
    public void monitorJvm(){

        var metrics=healthService.collectMetrics();

        log.info("=====JVM HEALTH =====");

        log.info("Heap Usage %: {}", metrics.heapUsagePercent);

        log.info("Threads: {}", metrics.threadCount);

        log.info("CPU Load: {}", metrics.cpuLoad);

        log.info("Status: {}", metrics.status);

        log.info("=============================================");
    }
}
