package lk.ijse.javaapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class AppController {

    @GetMapping
    public ResponseEntity<?> get() {
        return new ResponseEntity<>(
                "Java Spring Boot Application is running successfully!",
                HttpStatus.OK
        );
    }

    @GetMapping("/kill")
    public ResponseEntity<?> kill() {
        new Thread(()->{
            try {
                Thread.sleep(1000);
                System.out.println("Killing the application...");
                System.exit(1);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }).start();
        return new ResponseEntity<>(
                "Application will be killed in 5 seconds!",
                HttpStatus.OK
        );
    }
}
