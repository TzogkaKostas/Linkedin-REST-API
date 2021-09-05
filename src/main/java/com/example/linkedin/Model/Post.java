package com.example.linkedin.Model;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "post")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "post_id")
    private Integer postId;
    @Column(name = "text_content")
    private String textContent;

    @OneToOne
    @JoinColumn(name = "multimedia_id")
    private Multimedia multimedia;

    @OneToOne
    @JoinColumn(name = "user_creator")
    private User userCreator;

    @ManyToMany
    @JoinTable(
            name = "reacted_posts",
            joinColumns = @JoinColumn(name = "post_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id"))
    Set<User> reactedUsers;

    public Post() {
    }

    public Integer getPostId() {
        return postId;
    }

    public void setPostId(Integer postId) {
        this.postId = postId;
    }

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String textContent) {
        this.textContent = textContent;
    }

    public Multimedia getMultimedia() {
        return multimedia;
    }

    public void setMultimedia(Multimedia multimedia) {
        this.multimedia = multimedia;
    }

    public User getUserCreator() {
        return userCreator;
    }

    public void setUserCreator(User userCreator) {
        this.userCreator = userCreator;
    }

    public Set<User> getReactedUsers() {
        return reactedUsers;
    }

    public void setReactedUsers(Set<User> reactedUsers) {
        this.reactedUsers = reactedUsers;
    }

    public void insertReaction(User user) {
        this.reactedUsers.add(user);
    }
}