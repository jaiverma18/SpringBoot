package com.example.profileDemo.Service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class NotificationServiceImp implements NotificationService {
    
    @Override
    public String send()
    {
        return "Here is a notification";
    }
}
