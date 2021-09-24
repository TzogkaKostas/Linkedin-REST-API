package com.example.linkedin.Controller;

import com.example.linkedin.MapStruct.DTO.ConnectionDto;
import com.example.linkedin.MapStruct.DTO.ConnectionUserDto;
import com.example.linkedin.MapStruct.DTO.RequestDto;
import com.example.linkedin.Service.NetworkServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@CrossOrigin
@RequestMapping(value = "network")
public class NetworkController {
    private final NetworkServiceImpl networkServiceImpl;

    @Autowired
    public NetworkController(NetworkServiceImpl networkServiceImpl) {
        this.networkServiceImpl = networkServiceImpl;
    }

    @GetMapping(value = "/{userId}/incoming_requests")
    public List<ConnectionUserDto> getIncomingRequests(@PathVariable Integer userId) {
        return networkServiceImpl.getIncomingRequests(userId);
    }

    @PostMapping(value = "/request")
    public ResponseEntity<String> saveRequest(@RequestBody RequestDto requestDto) {
        if (requestDto.getUserFrom() == null || requestDto.getUserTo() == null)
            return new ResponseEntity<>("userFrom and userTo are required", HttpStatus.BAD_REQUEST);

        if (networkServiceImpl.saveRequest(requestDto) != 1)
            return new ResponseEntity<>("userFrom or userTo doesn't exist", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/incoming_request")
    public ResponseEntity<String> deleteRequest(@RequestBody RequestDto requestDto) {
        System.out.println(requestDto);
        if (requestDto.getUserFrom() == null || requestDto.getUserTo() == null)
            return new ResponseEntity<>("userFrom and userTo are required", HttpStatus.BAD_REQUEST);

        if (networkServiceImpl.deleteRequest(requestDto) != 1)
            return new ResponseEntity<>("userFrom or userTo doesn't exist", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/{userId}/connections")
    public List<ConnectionUserDto> getConnections(@PathVariable Integer userId) {
        return networkServiceImpl.getConnections(userId);
    }

    @PostMapping(value = "/connection")
    public ResponseEntity<String> saveConnection(@RequestBody ConnectionDto connectionDto) {
        if (connectionDto.getUserA() == null || connectionDto.getUserB() == null)
            return new ResponseEntity<>("userA and userB are required", HttpStatus.BAD_REQUEST);

        if (networkServiceImpl.saveConnection(connectionDto) != 1)
            return new ResponseEntity<>("userA or userB doesn't exist", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/connection")
    public ResponseEntity<Boolean> getConnection(@RequestParam String userIdA,
                                                 @RequestParam String userIdB) {
        if (userIdA == null || userIdB == null)
            return new ResponseEntity<>(false, HttpStatus.BAD_REQUEST);

        if (!networkServiceImpl.getConnection(Integer.parseInt(userIdA), Integer.parseInt(userIdB)))
            return new ResponseEntity<>(false, HttpStatus.NOT_FOUND);

        return ResponseEntity.ok(true);
    }


    @DeleteMapping(value = "/connection")
    public ResponseEntity<String> deleteConnection(@RequestBody ConnectionDto connectionDto) {
        if (connectionDto.getUserA() == null || connectionDto.getUserB() == null)
            return new ResponseEntity<>("userA and userB are required", HttpStatus.BAD_REQUEST);

        if (networkServiceImpl.deleteConnection(connectionDto) != 1)
            return new ResponseEntity<>("userA or userB doesn't exist", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/users")
    public List<ConnectionUserDto> getUsers(@RequestParam String query) {
        return networkServiceImpl.getUsers(query);
    }
}
