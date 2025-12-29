package com.project.Service;

import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.objdetect.CascadeClassifier;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct; // Use javax.annotation.PostConstruct if on older Java
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

@Service
public class FaceDetectionService {

    private CascadeClassifier faceDetector;

    // Remove the logic from the constructor to avoid startup crashes
    public FaceDetectionService() {}

    @PostConstruct
    public void init() {
        try {
            // 1. Load the file from the classpath (works inside JARs)
            InputStream inputStream = getClass().getResourceAsStream("/haarcascade_frontalface_default.xml");

            // 2. Create a temporary file on the OS filesystem
            File tempFile = File.createTempFile("haarcascade", ".xml");
            tempFile.deleteOnExit(); // Clean up on exit

            // 3. Copy content from JAR to the temp file
            Files.copy(inputStream, tempFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            // 4. Load the classifier using the real file path
            faceDetector = new CascadeClassifier(tempFile.getAbsolutePath());

            if (faceDetector.empty()) {
                System.err.println("Failed to load CascadeClassifier!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isFacePresent(String imagePath) {
        Mat image = Imgcodecs.imread(imagePath);
        if (image.empty()) return false;

        MatOfRect faces = new MatOfRect();
        faceDetector.detectMultiScale(image, faces);
        return faces.toArray().length > 0;
    }
}