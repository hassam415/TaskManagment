package com.example.taskmanagement.timeworkload;

import android.os.SystemClock;

public class ServerClock {
    private static volatile long offset;
    private static volatile boolean synced = false;

    public static void sync(long serverMillis) {
        if (serverMillis > 0) {
            offset = serverMillis - SystemClock.elapsedRealtime();
            synced = true;
        }
    }

    public static long now() {
        return synced ? SystemClock.elapsedRealtime() + offset
                : System.currentTimeMillis();
    }
}
