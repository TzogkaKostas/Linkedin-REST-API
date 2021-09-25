package com.example.linkedin.Controller;

import com.example.linkedin.MapStruct.DTO.*;
import com.example.linkedin.Model.Comment;
import com.example.linkedin.Service.PostServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@CrossOrigin
@RequestMapping(value = "post")
public class PostController {

    private final PostServiceImpl postServiceImpl;

    @Autowired
    public PostController(PostServiceImpl postServiceImpl) {
        this.postServiceImpl = postServiceImpl;
    }

    @PostMapping(value = {"/", ""})
    public ResponseEntity<String> savePost(@RequestBody PostDto postDto) {
        if (postDto.getUserIdCreator() == null)
            return new ResponseEntity<>("userIdCreator is required", HttpStatus.BAD_REQUEST);

        postServiceImpl.savePost(postDto);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/{userId}")
    public List<PostDto> getPosts(@PathVariable Integer userId) {
        return postServiceImpl.getPosts(userId);
    }

    @PostMapping(value = "/comment")
    public ResponseEntity<String> saveComment(@RequestBody CommentDto commentDto) {
        if (commentDto.getUserIdCreator() == null || commentDto.getPostId() == null)
            return new ResponseEntity<>("userIdCreator and postId are required", HttpStatus.BAD_REQUEST);

        postServiceImpl.saveComment(commentDto);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/{postId}/reactions")
    public List<ConnectionUserDto> getReactions(@PathVariable Integer postId) {
        return postServiceImpl.getReactions(postId);
    }

    @GetMapping(value = "/{postId}/comments")
    public List<CommentDto> getComments(@PathVariable Integer postId) {
        return postServiceImpl.getComments(postId);
    }

    @PostMapping(value = "/reaction")
    public ResponseEntity<String> saveReaction(@RequestBody ReactionDto reactionDto) {
        if (reactionDto.getUserId() == null || reactionDto.getPostId() == null)
            return new ResponseEntity<>("userId and postId are required", HttpStatus.BAD_REQUEST);

        postServiceImpl.saveReaction(reactionDto);

        return ResponseEntity.ok("OK");
    }

}
