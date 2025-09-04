package com.socket.webSocket.service;

import com.socket.webSocket.repositery.Notificationrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ClearUpService {

    @Autowired
    public Notificationrepo repository;

    // Run every day at midnight
    @Scheduled(cron = "0 0 0 * * ?")
    public void deleteOldNotifications() {
        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);
        repository.findAll().forEach(n -> {
            if (n.getCreatedAt().isBefore(sevenDaysAgo)) {
                repository.delete(n);
            }
        });
    }



}
