package com.example.onboard.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
@Getter
@Setter
public class ScheduledJob  implements Comparable<ScheduledJob>{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    private Long intervalSeconds;
    private Instant nextRunTime;
    private Runnable task;

    //
    public int compareTo(ScheduledJob other) {
        return this.nextRunTime.compareTo(other.nextRunTime);
    }
}
