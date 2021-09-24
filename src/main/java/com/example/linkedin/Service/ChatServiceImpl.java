package com.example.linkedin.Service;

import com.example.linkedin.MapStruct.DTO.ChatDto;
import com.example.linkedin.MapStruct.DTO.ConnectionUserDto;
import com.example.linkedin.MapStruct.DTO.MessageDto;
import com.example.linkedin.MapStruct.Mapper.MapStructMapper;
import com.example.linkedin.Model.Chat;
import com.example.linkedin.Model.Message;
import com.example.linkedin.Model.User;
import com.example.linkedin.Repository.ChatRepository;
import com.example.linkedin.Repository.MessageRepository;
import com.example.linkedin.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.sql.Timestamp;
import java.util.*;

@Service
public class ChatServiceImpl implements ChatService {

    private final UserRepository userRepository;
    private final ChatRepository chatRepository;
    private final MessageRepository messageRepository;
    private final EntityManager entityManager;

    @Autowired
    public ChatServiceImpl(UserRepository userRepository, ChatRepository chatRepository,
                           MessageRepository messageRepository, EntityManager entityManager) {
        this.userRepository = userRepository;
        this.chatRepository = chatRepository;
        this.messageRepository = messageRepository;
        this.entityManager = entityManager;
    }

    public List<ChatDto> getChats(Integer userId) {
        User user = entityManager.getReference(User.class, userId);
        List<Chat> chats = chatRepository.findByUserAOrUserB(user, user);
        if (chats.isEmpty())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.chatsToChatsDto(chats);
    }

    public int saveChat(ChatDto chatDto) {
        if (!userRepository.existsById(chatDto.getUserIdA()) ||
            !userRepository.existsById(chatDto.getUserIdB()))
            return -1;

        Chat chat = MapStructMapper.INSTANCE.chatDtoToChat(chatDto);

        User userA = entityManager.getReference(User.class, chatDto.getUserIdA());
        chat.setUserA(userA);
        User userB = entityManager.getReference(User.class, chatDto.getUserIdB());
        chat.setUserB(userB);

        Chat searchChat = chatRepository.findByUserAAndUserB(userA, userB);
        if (searchChat == null)
            searchChat = chatRepository.findByUserAAndUserB(userB, userA);

        if (searchChat == null)
            chatRepository.save(chat);

        return 1;
    }

    public List<MessageDto> getMessages(Integer chatId) {
        List<Message> messages = messageRepository.findByChatChatIdOrderByCreateTime(chatId);
        if (messages.isEmpty())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.messagesToMessagesDto(messages);
    }

    public List<MessageDto> getUserMessages(Integer userIdA, Integer userIdB) {
        User userA = entityManager.getReference(User.class, userIdA);
        User userB = entityManager.getReference(User.class, userIdB);

        Chat chat = chatRepository.findByUserAAndUserB(userA, userB);
        if (chat == null)
            chat = chatRepository.findByUserAAndUserB(userB, userA);


        List<Message> messages = messageRepository.findByChatChatIdOrderByCreateTime(chat.getChatId());
        if (messages.isEmpty())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.messagesToMessagesDto(messages);
    }

    public int saveMessage(MessageDto messageDto) {
        Message message = MapStructMapper.INSTANCE.messageDtoToMessage(messageDto);

        User userSender = entityManager.getReference(User.class, messageDto.getUserIdSender());
        message.setUserSender(userSender);
        User userReceiver = entityManager.getReference(User.class, messageDto.getUserIdReceiver());
        message.setUserReceiver(userReceiver);
        message.setCreateTime(getTimeStamp());

        Chat chat = chatRepository.findByUserAAndUserB(userSender, userReceiver);
        if (chat == null)
            chat = chatRepository.findByUserAAndUserB(userReceiver, userSender);

        message.setChat(chat);

        messageRepository.save(message);

        return 1;
    }

    public List<ConnectionUserDto> getChatUsers(Integer userId) {
        User user = entityManager.getReference(User.class, userId);
        List<Chat> chats = chatRepository.findByUserAOrUserB(user, user);
        if (chats.isEmpty())
            return Collections.emptyList();

        List<ConnectionUserDto> connectionUserDtos = new ArrayList<>();

        for (Chat chat : chats) {
            if (userId.equals(chat.getUserA().getUserId()))
                connectionUserDtos.add(MapStructMapper.INSTANCE.userToConnectionUserDto(chat.getUserB()));
            else
                connectionUserDtos.add(MapStructMapper.INSTANCE.userToConnectionUserDto(chat.getUserA()));

        }

        return connectionUserDtos;
    }

    private String getTimeStamp() {
        return new Timestamp(new Date().getTime()).toString();
    }


}
