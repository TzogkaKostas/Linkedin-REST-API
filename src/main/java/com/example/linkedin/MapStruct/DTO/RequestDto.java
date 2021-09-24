package com.example.linkedin.MapStruct.DTO;

public class RequestDto {
    private Integer userFrom;
    private Integer userTo;

    public RequestDto(Integer userFrom, Integer userTo) {
        this.userFrom = userFrom;
        this.userTo = userTo;
    }

    @Override
    public String toString() {
        return "RequestDto{" +
                "userFrom=" + userFrom +
                ", userTo=" + userTo +
                '}';
    }

    public Integer getUserFrom() {
        return userFrom;
    }

    public void setUserFrom(Integer userFrom) {
        this.userFrom = userFrom;
    }

    public Integer getUserTo() {
        return userTo;
    }

    public void setUserTo(Integer userTo) {
        this.userTo = userTo;
    }
}
