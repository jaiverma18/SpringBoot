package com.example.profileDemo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.profileDemo.Service.NotificationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/demo/notification")
public class NotificationController {
    NotificationService notificationService;

    private NotificationController(NotificationService notificationService)
    {
        this.notificationService=notificationService;
    }

    @GetMapping()
     public ResponseEntity<String> sendNotification() {
       String s = notificationService.send();
       return ResponseEntity.ok(s);
    }
    
    
}
