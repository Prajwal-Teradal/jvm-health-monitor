package com.example.jvm_health_monitor.monitor;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.List;

public class GCMonitor {
    public static long getGCCount(){
        List<GarbageCollectorMXBean> gcBeans= ManagementFactory.getGarbageCollectorMXBeans();

        long total=0;
        for(GarbageCollectorMXBean gc: gcBeans) {
            long count=gc.getCollectionCount();

            if(count != -1)
                total += count;
        }

        return total;
    }
}
