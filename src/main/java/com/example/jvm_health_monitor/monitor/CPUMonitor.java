package com.example.jvm_health_monitor.monitor;

import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;

public class CPUMonitor {
    public static double getCpuLoad() {
        OperatingSystemMXBean os=(OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

        return os.getSystemCpuLoad()*100;
    }
}
