package com.example.linkedin.Service;

import com.example.linkedin.MapStruct.DTO.*;
import com.example.linkedin.MapStruct.Mapper.MapStructMapper;
import com.example.linkedin.Model.*;
import com.example.linkedin.Repository.CommentRepository;
import com.example.linkedin.Repository.PostRepository;
import com.example.linkedin.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PostServiceImpl implements ChatService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    private final EntityManager entityManager;

    @Autowired
    public PostServiceImpl(UserRepository userRepository, PostRepository postRepository,
                           CommentRepository commentRepository, EntityManager entityManager) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
        this.entityManager = entityManager;
    }

    public int savePost(PostDto postDto) {
        Post post = MapStructMapper.INSTANCE.postDtoToPost(postDto);
        User user = entityManager.getReference(User.class, postDto.getUserIdCreator());
        post.setUserCreator(user);

        postRepository.save(post);

        return 1;
    }

    public List<PostDto> getPosts(Integer userId) {
        Optional<User> user = userRepository.findById(userId);
        if (!user.isPresent())
            return Collections.emptyList();

        user.get().getConnections().add(user.get());

        List<Post> posts = postRepository.findAllByUserCreatorIn(user.get().getConnections());

        // TODO: Add posts that connected users reacted

        return MapStructMapper.INSTANCE.postsToPostsDto(posts);
    }

    public int saveComment(CommentDto commentDto) {
        Comment comment = MapStructMapper.INSTANCE.commentDtoToComment(commentDto);

        Post post = entityManager.getReference(Post.class, commentDto.getPostId());
        comment.setPost(post);
        User userCreator = entityManager.getReference(User.class, commentDto.getUserIdCreator());
        comment.setUserCreator(userCreator);

        commentRepository.save(comment);

        return 1;
    }

    public List<ConnectionUserDto> getReactions(Integer postId) {
        Optional<Post> post = postRepository.findById(postId);
        if (!post.isPresent())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.usersToConnectionUsersDto(post.get().getReactedUsers());
    }

    public List<CommentDto> getComments(Integer postId) {
        Post post = entityManager.getReference(Post.class, postId);

        List<Comment> comments = commentRepository.findAllByPost(post);
        if (comments.isEmpty())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.commentsToCommentDto(comments);
    }

    public int saveReaction(ReactionDto reactionDto) {
        Optional<User> user = userRepository.findById(reactionDto.getUserId());
        if (!user.isPresent())
            return -1;

        Optional<Post> post = postRepository.findById(reactionDto.getPostId());
        if (!post.isPresent())
            return -1;

        post.get().insertReaction(user.get());

        postRepository.save(post.get());
        return 1;
    }
}
