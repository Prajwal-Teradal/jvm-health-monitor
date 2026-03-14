package com.example.jvm_health_monitor.service;

import com.example.jvm_health_monitor.analyzer.HealthAnalyzer;
import com.example.jvm_health_monitor.model.HealthMetrics;
import com.example.jvm_health_monitor.monitor.GCMonitor;
import com.example.jvm_health_monitor.monitor.MemoryMonitor;
import com.example.jvm_health_monitor.monitor.ThreadMonitor;

public class HealthService {
    public HealthMetrics collectMetrics() {
        HealthMetrics metrics=new HealthMetrics();

        metrics.heapUsed= MemoryMonitor.getHeapUsed();
        metrics.heapMax=MemoryMonitor.getHeapMax();
        metrics.heapUsagePercent=((double) metrics.heapUsed/metrics.heapMax)* 100;
        metrics.threadCount= ThreadMonitor.getThreadCount();
        metrics.deadlocks=ThreadMonitor.getDeadlockCount();
        metrics.gcCount= GCMonitor.getGCCount();
        metrics.status= HealthAnalyzer.analyze(metrics);
        return metrics;
    }
}
