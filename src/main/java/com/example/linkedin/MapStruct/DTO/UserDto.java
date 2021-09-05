package com.example.linkedin.MapStruct.DTO;

public class UserDto {
    private Integer userId;
    private String username;
    private String password;
    private String name;
    private String surname;
    private String phoneNumber;
    private String workingPosition;
    private Double workingPlace;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getWorkingPosition() {
        return workingPosition;
    }

    public void setWorkingPosition(String workingPosition) {
        this.workingPosition = workingPosition;
    }

    public Double getWorkingPlace() {
        return workingPlace;
    }

    public void setWorkingPlace(Double workingPlace) {
        this.workingPlace = workingPlace;
    }

    @Override
    public String toString() {
        return "UserDto{" +
                "id=" + userId +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", workingPosition='" + workingPosition + '\'' +
                ", workingPlace=" + workingPlace +
                '}';
    }
}
