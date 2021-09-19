package com.example.linkedin.Service;

import com.example.linkedin.MapStruct.DTO.*;
import com.example.linkedin.MapStruct.Mapper.MapStructMapper;
import com.example.linkedin.Model.User;
import com.example.linkedin.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.*;

@Service
public class NetworkServiceImpl implements NetworkService {
    private final UserRepository userRepository;
    private final EntityManager entityManager;

    @Autowired
    public NetworkServiceImpl(UserRepository userRepository, EntityManager entityManager) {
        this.userRepository = userRepository;
        this.entityManager = entityManager;
    }

    public List<ConnectionUserDto>  getIncomingRequests(Integer userId) {
        Optional<User> user = userRepository.findById(userId);
        if (!user.isPresent())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.usersToConnectionUsersDto(user.get().getIncomingRequests());
    }

    public int saveRequest(RequestDto requestDto) {
        Optional<User> userFrom = userRepository.findById(requestDto.getUserFrom());
        if (!userFrom.isPresent())
            return -1;

        Optional<User> userTo = userRepository.findById(requestDto.getUserTo());
        if (!userTo.isPresent())
            return -1;

        userFrom.get().insertOutgoingRequest(userTo.get());

        userRepository.save(userFrom.get());
        return 1;
    }

    public int deleteRequest(RequestDto requestDto) {
        Optional<User> userFrom = userRepository.findById(requestDto.getUserFrom());
        if (!userFrom.isPresent())
            return -1;

        Optional<User> userTo = userRepository.findById(requestDto.getUserTo());
        if (!userTo.isPresent())
            return -1;

        userFrom.get().deleteOutgoingRequest(userTo.get());

        userRepository.save(userFrom.get());
        return 1;
    }

    public List<ConnectionUserDto>  getConnections(Integer userId) {
        Optional<User> user = userRepository.findById(userId);
        if (!user.isPresent())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.usersToConnectionUsersDto(user.get().getConnections());
    }

    public int saveConnection(ConnectionDto connectionDto) {
        Optional<User> userA = userRepository.findById(connectionDto.getUserA());
        if (!userA.isPresent())
            return -1;

        Optional<User> userB = userRepository.findById(connectionDto.getUserB());
        if (!userB.isPresent())
            return -1;

        userA.get().insertConnection(userB.get());
        userB.get().insertConnection(userA.get());

        userRepository.save(userA.get());
        userRepository.save(userB.get());

        deleteRequest(new RequestDto(connectionDto.getUserB(), connectionDto.getUserA()));

        return 1;
    }

    public boolean getConnection(Integer userIdA, Integer userIdB) {
        System.out.println(userIdA);
        System.out.println(userIdB);

        Optional<User> userA = userRepository.findById(userIdA);
        if (!userA.isPresent())
            return false;

        Optional<User> userB = userRepository.findById(userIdB);
        if (!userB.isPresent())
            return false;

        for (User user : userA.get().getConnections())
            if (user.getUserId().equals(userIdB))
                return true;

        return false;
    }

    public int deleteConnection(ConnectionDto connectionDto) {
        Optional<User> userFrom = userRepository.findById(connectionDto.getUserA());
        if (!userFrom.isPresent())
            return -1;

        Optional<User> userTo = userRepository.findById(connectionDto.getUserB());
        if (!userTo.isPresent())
            return -1;

        userFrom.get().deleteConnection(userTo.get());

        userRepository.save(userFrom.get());
        return 1;
    }

    public List<ConnectionUserDto> getUsers(String query) {
        System.out.println(query);
        List<User> users = userRepository.findUsers(query);

        if (users.isEmpty())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.usersToConnectionUsersDto(users);
    }

}
