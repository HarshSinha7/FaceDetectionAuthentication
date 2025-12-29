package com.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import nu.pattern.OpenCV; // Import this from the OpenPnP dependency

@SpringBootApplication
public class FaceDetectionApplication {

    static {
        OpenCV.loadShared();
    }

    public static void main(String[] args) {
        SpringApplication.run(FaceDetectionApplication.class, args);
    }
}