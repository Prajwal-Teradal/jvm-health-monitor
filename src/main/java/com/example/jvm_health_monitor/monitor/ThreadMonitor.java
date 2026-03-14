package com.example.jvm_health_monitor.monitor;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;

public class ThreadMonitor {
    public static int getThreadCount() {
        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();

        return threadMXBean.getThreadCount();
    }

    public static int getDeadlockCount() {
        ThreadMXBean threadMXBean=ManagementFactory.getThreadMXBean();

        long[] deadlocks=threadMXBean.findDeadlockedThreads();

        if(deadlocks==null) return 0;
        return deadlocks.length;
    }
}
