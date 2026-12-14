package com.complaintportal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class ComplaintPortalApplication {

    public static void main(String[] args) {
        // Complaint dates are shown in this zone regardless of where the server runs
        String zone = System.getenv().getOrDefault("APP_TIMEZONE", "Asia/Kolkata");
        TimeZone.setDefault(TimeZone.getTimeZone(zone));

        SpringApplication.run(ComplaintPortalApplication.class, args);
    }
}
