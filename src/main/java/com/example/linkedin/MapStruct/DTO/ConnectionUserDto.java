package com.example.linkedin.MapStruct.DTO;

public class ConnectionUserDto {
    private Integer userId;
    private String name;
    private String surname;
    private String workingPosition;
    private Double workingPlace;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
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
}
