package com.example.linkedin.Repository;

import com.example.linkedin.Model.Chat;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Message;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface MessageRepository extends CrudRepository<Message, Integer> {
    List<Message> findByChatChatIdOrderByCreateTime(Integer chatId);

}
