package com.spring.notification_service.controller;

import com.spring.notification_service.dto.request.SendMailRequest;
import com.spring.notification_service.service.EmailService;
import com.spring.notification_service.service.NotificationService;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@RestController
@Data
@RequestMapping("/noti/internal")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class InternalNotification {
    NotificationService notificationService;
    EmailService emailService;

    @PostMapping("/sendNotiCreateAccount")
    public String sendNotiCreateAccount (@RequestBody SendMailRequest request) {
        emailService.sendHtmlEmail(request);
        return "Sent email create account!";
    }

    @GetMapping("/hello")
    public String sayHi() {
        return "Hello";
    }
}
