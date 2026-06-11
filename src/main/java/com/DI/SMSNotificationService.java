package com.DI;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component
//@Qualifier("SMS")
@ConditionalOnProperty(name = "notification.type",havingValue = "SMS")
public class SMSNotificationService implements NotificationService{

    public void send(String message){
        System.out.println("SMS Service "+message);
    }
}
