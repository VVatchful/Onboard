package com.example.onboard.service;

import com.example.onboard.model.ScheduledJob;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.PriorityBlockingQueue;

// Ordering elements based on their priority and is unbounded meaning that put() and offer() will never block
public class Scheduler {
    private final PriorityBlockingQueue<ScheduledJob> queue = new PriorityBlockingQueue<>();
    private volatile boolean running = false;

    public void addJob(ScheduledJob job) {
        queue.add(job);
    }

    public void start() {
        running = true;
        new Thread(this::runLoop).start();
    }

    public void stop() {
        running = false;
    }

    private void runLoop() {
        while (running) {
            ScheduledJob job = queue.peek();
            if (job == null) {
                sleepQuietly(100);
                continue;
            }
            long waitMillis = Duration.between(Instant.now(), job.getNextRunTime()).toMillis();
            if (waitMillis <= 0) {
                queue.poll();
                job.getTask().run();
                job.setNextRunTime(Instant.now().plusSeconds(job.getIntervalSeconds()));
                queue.add(job);
            } else {
                sleepQuietly(Math.min(waitMillis, 100));
            }
        }
    }
    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
