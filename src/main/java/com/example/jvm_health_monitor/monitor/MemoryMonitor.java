package com.example.jvm_health_monitor.monitor;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;

public class MemoryMonitor {

    public static long getHeapUsed(){
        MemoryMXBean memoryMXBean= ManagementFactory.getMemoryMXBean();

        MemoryUsage heap=memoryMXBean.getHeapMemoryUsage();

        return heap.getUsed();
    }

    public static long getHeapMax(){
        MemoryMXBean memoryMXBean=ManagementFactory.getMemoryMXBean();
        MemoryUsage heap=memoryMXBean.getHeapMemoryUsage();
        return heap.getMax();
    }
}
