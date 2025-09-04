package com.socket.webSocket.service;

import com.socket.webSocket.dtos.Notificationdto;
import com.socket.webSocket.entity.Notification;
import com.socket.webSocket.repositery.Notificationrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class notificationService {

    @Autowired
    public Notificationrepo repository;


    public Notification saveNotification(Notificationdto dto){
        Notification entity=new Notification();
        entity.setTitle(dto.getTitle());
        entity.setMessage(dto.getMessage());
        entity.setLink(dto.getLink());
        entity.setCreatedAt(LocalDateTime.now());
        return repository.save(entity);

    }


    public List<Notification> getAllNotifications() {
        return repository.findAll();
    }
}
