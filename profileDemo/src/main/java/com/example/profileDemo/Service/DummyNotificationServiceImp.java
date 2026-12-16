package com.example.profileDemo.Service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class DummyNotificationServiceImp implements NotificationService {

    @Override
    public String send(){
        //actual notification sent
        return "Actually a notification is seny";
    }
    
}
