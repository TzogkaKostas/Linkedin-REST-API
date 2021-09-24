package com.example.linkedin.Controller;

import com.example.linkedin.MapStruct.DTO.ChatDto;
import com.example.linkedin.MapStruct.DTO.ConnectionUserDto;
import com.example.linkedin.MapStruct.DTO.MessageDto;
import com.example.linkedin.Service.ChatServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@CrossOrigin
@RequestMapping(value = "chat")
public class ChatController {

    private final ChatServiceImpl chatServiceImpl;

    @Autowired
    public ChatController(ChatServiceImpl chatServiceImpl) {
        this.chatServiceImpl = chatServiceImpl;
    }

    @GetMapping(value = "/{userId}")
    public List<ChatDto> getChats(@PathVariable Integer userId) {
        return chatServiceImpl.getChats(userId);
    }

    @PostMapping(value = {"", "/"})
    public ResponseEntity<String> saveChat(@RequestBody ChatDto chatDto) {
        if (chatDto.getUserIdA() == null || chatDto.getUserIdB() == null)
            return new ResponseEntity<>("userA and userB are required", HttpStatus.BAD_REQUEST);

        if (chatServiceImpl.saveChat(chatDto) != 1)
            return new ResponseEntity<>("userA or userB doesn't exist", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/{chatId}/messages")
    public List<MessageDto> getMessages(@PathVariable Integer chatId) {
        return chatServiceImpl.getMessages(chatId);
    }

    @GetMapping(value = "/messages/{userIdA}/{userIdB}")
    public List<MessageDto> getUserMessages(@PathVariable Integer userIdA, @PathVariable Integer userIdB) {
        return chatServiceImpl.getUserMessages(userIdA, userIdB);
    }

    @PostMapping(value = "/message")
    public ResponseEntity<String> saveMessage(@RequestBody MessageDto messageDto) {
        if (messageDto.getUserIdReceiver() == null
            || messageDto.getUserIdSender() == null)
            return new ResponseEntity<>("userSender, userReceiver and chatId are required", HttpStatus.BAD_REQUEST);

        chatServiceImpl.saveMessage(messageDto);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/users/{userId}")
    public List<ConnectionUserDto> getChatUsers(@PathVariable Integer userId) {
        return chatServiceImpl.getChatUsers(userId);
    }

}
