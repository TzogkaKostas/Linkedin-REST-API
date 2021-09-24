package com.example.linkedin.Repository;

import com.example.linkedin.Model.Chat;
import com.example.linkedin.Model.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ChatRepository extends CrudRepository<Chat, Integer> {
    List<Chat> findByUserAOrUserB(User userA, User userB);
    Chat findByUserAAndUserB(User userA, User userB);
}
