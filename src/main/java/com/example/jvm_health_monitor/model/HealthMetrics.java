package com.example.jvm_health_monitor.model;

public class HealthMetrics {
    public long heapUsed;
    public long heapMax;
    public double heapUsagePercent;

    public int threadCount;
    public int deadlocks;

    public double cpuLoad;

    public long gcCount;

    public String status;

}
