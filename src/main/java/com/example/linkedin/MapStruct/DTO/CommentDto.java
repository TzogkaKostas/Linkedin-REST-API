package com.example.linkedin.MapStruct.DTO;

import com.example.linkedin.Model.Post;

public class CommentDto {
    private Integer commentId;
    private String commentText;
    private String location;
    private String company;
    private String jobType;
    private String description;
    private Integer userIdCreator;
    private Integer postId;


    public Integer getCommentId() {
        return commentId;
    }

    public void setCommentId(Integer commentId) {
        this.commentId = commentId;
    }

    public String getCommentText() {
        return commentText;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getUserIdCreator() {
        return userIdCreator;
    }

    public void setUserIdCreator(Integer userIdCreator) {
        this.userIdCreator = userIdCreator;
    }

    public Integer getPostId() {
        return postId;
    }

    public void setPostId(Integer postId) {
        this.postId = postId;
    }
}
