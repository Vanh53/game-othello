package com.spring.notification_service.service;

import com.spring.notification_service.dto.request.SendMailRequest;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@Data
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class NotificationService {


    public void sendNotiCreateAccount(SendMailRequest request) {
    }
}
