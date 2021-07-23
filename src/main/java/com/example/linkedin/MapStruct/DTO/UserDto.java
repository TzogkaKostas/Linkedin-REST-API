package com.example.linkedin.MapStruct.DTO;

public class UserDto {
    private String email;
    private String password;
    private String name;
    private String surname;
    private String workingPosition;
    private Double workingPlace;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", workingPosition='" + workingPosition + '\'' +
                ", workingPlace=" + workingPlace +
                '}';
    }
}
