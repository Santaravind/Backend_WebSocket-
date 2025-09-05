package com.socket.webSocket.controller;

import com.socket.webSocket.dtos.Notificationdto;
import com.socket.webSocket.entity.Notification;
import com.socket.webSocket.service.notificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class WebSocketController {

    @Autowired
    public notificationService  service;

    @MessageMapping("/sendNotification")
    @SendTo("/topic/notifications")
    public Notificationdto sendNotification(@Payload Notificationdto dto){

        service.saveNotification(dto);

        return dto;

    }

//
//    public String sendNotification(@Payload String message){
//        System.out.println("Message"+message);
//        return message;
//    }


//    public Notificationdto sendNotification(@Payload Notificationdto dto){
//
//        service.saveNotification(dto);
//
//        return dto;
//         //return  message;
//    }
//
//    @GetMapping("/getAllNotifications")
//    public List<Notification> getAll() {
//        return service.getAllNotifications();
//    }

}
