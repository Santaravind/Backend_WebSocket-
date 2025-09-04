package com.socket.webSocket.repositery;

import com.socket.webSocket.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Notificationrepo  extends JpaRepository<Notification,Long> {
}
