package com.socket.webSocket.controller;

import com.socket.webSocket.dtos.Notificationdto;
import com.socket.webSocket.entity.Notification;
import com.socket.webSocket.service.notificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin
@RequestMapping("/api/notification")
@RestController
public class NotificationController {

    @Autowired
    public notificationService service;

    // ✅ Fetch all notifications
    @GetMapping("/all")
    public List<Notification> getAll() {
        return service.getAllNotifications();
    }

    // ✅ Optional: Save notification via REST (not WebSocket)
//    @PostMapping("/save")
//    public Notification save(@RequestBody Notificationdto dto) {
//        return service.saveNotification(dto);
//    }

}
