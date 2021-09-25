package com.example.linkedin.MapStruct.Mapper;

import com.example.linkedin.MapStruct.DTO.*;
import com.example.linkedin.Model.*;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Set;

@Mapper(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MapStructMapper {
    MapStructMapper INSTANCE = Mappers.getMapper( MapStructMapper.class );

    User userDtoToUser(UserDto userDto);
    @Mapping(target = "imageId", source = "user.multimedia.multimediaId")
    UserDto userToUserDto(User user);
    @Mapping(target = "imageId", source = "user.multimedia.multimediaId")
    ConnectionUserDto userToConnectionUserDto(User user);
    List<ConnectionUserDto> usersToConnectionUsersDto(Set<User> users);
    List<ConnectionUserDto> usersToConnectionUsersDto(List<User> users);
    void updateFromUserDto(UserDto userDto, @MappingTarget User user);

    Education educationDtoToEducation(EducationDto educationDto);
    @Mapping(target = "userId", source = "education.user.userId")
    EducationDto educationToEducationDto(Education education);
    List<EducationDto> educationsToEducationsDto(List<Education> certifications);
    void updateFromEducationDto(EducationDto educationDto, @MappingTarget Education education);

    Experience experienceDtoToExperience(ExperienceDto experienceDto);
    @Mapping(target = "userId", source = "experience.user.userId")
    ExperienceDto experienceToExperienceDto(Experience experience);
    List<ExperienceDto> experiencesToExperiencesDto(List<Experience> experiences);
    void updateFromExperienceDto(ExperienceDto experienceDto, @MappingTarget Experience experience);

    Certification certificationDtoToCertification(CertificationDto certificationDto);
    @Mapping(target = "userId", source = "certification.user.userId")
    CertificationDto certificationToCertificationDto(Certification certification);
    List<CertificationDto> certificationsToCertificationsDto(List<Certification> certifications);
    void updateFromCertificationDto(CertificationDto certificationDto, @MappingTarget Certification certification);

    Chat chatDtoToChat(ChatDto chatDto);
    @Mapping(target = "userIdA", source = "chat.userA.userId")
    @Mapping(target = "userIdB", source = "chat.userB.userId")
    ChatDto chatToChatDto(Chat chat);
    List<ChatDto> chatsToChatsDto(List<Chat> chats);

    Message messageDtoToMessage(MessageDto messageDto);
    @Mapping(target = "userIdSender", source = "message.userSender.userId")
    @Mapping(target = "userIdReceiver", source = "message.userReceiver.userId")
    MessageDto messageToMessageDto(Message message);
    List<MessageDto> messagesToMessagesDto(List<Message> messages);

    Job jobDtoToJob(JobDto jobDto);
    List<JobDto> jobsToJobsDto(List<Job> jobs);

    Post postDtoToPost(PostDto postDto);
    @Mapping(target = "userIdCreator", source = "post.userCreator.userId")
    PostDto postToPostDto(Post post);
    List<PostDto> postsToPostsDto(List<Post> posts);

    Comment commentDtoToComment(CommentDto commentDto);
    @Mapping(target = "userIdCreator", source = "comment.userCreator.userId")
    @Mapping(target = "postId", source = "comment.post.postId")
    CommentDto commentDtoToComment(Comment comment);
    List<CommentDto> commentsToCommentDto(List<Comment> comments);

    Multimedia multimediaDtoToMultimedia(MultimediaDto multimediaDto);
    MultimediaDto multimediaToMultimediaDto(Multimedia multimedia);



}
