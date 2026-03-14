package com.example.jvm_health_monitor.analyzer;

import com.example.jvm_health_monitor.model.HealthMetrics;

public class HealthAnalyzer {
    public static String analyze(HealthMetrics metrics)
    {
        if(metrics.deadlocks > 0)
            return "CRITICAL";

        if(metrics.heapUsagePercent>90)
            return "CRITICAL";

        if(metrics.heapUsagePercent>80)
            return "WARNING";

        if(metrics.cpuLoad>85)
            return "WARNING";

        return "HEALTHY";
    }
}
