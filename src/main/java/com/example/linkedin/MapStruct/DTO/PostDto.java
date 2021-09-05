package com.example.linkedin.MapStruct.DTO;

public class PostDto {
    private Integer postId;
    private String textContent;
    private Integer multimediaId;
    private Integer userIdCreator;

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

    public Integer getMultimediaId() {
        return multimediaId;
    }

    public void setMultimediaId(Integer multimediaId) {
        this.multimediaId = multimediaId;
    }

    public Integer getUserIdCreator() {
        return userIdCreator;
    }

    public void setUserIdCreator(Integer userIdCreator) {
        this.userIdCreator = userIdCreator;
    }

    @Override
    public String toString() {
        return "PostDto{" +
                "postId=" + postId +
                ", textContent='" + textContent + '\'' +
                ", multimediaId=" + multimediaId +
                ", userIdCreator=" + userIdCreator +
                '}';
    }
}
