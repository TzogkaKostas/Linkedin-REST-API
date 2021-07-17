package com.example.linkedin.Model;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "user")
public class User {
    @Id
    private String email;
    private String password;
    private String name;
    private String surname;
    @Column(name = "working_position")
    private String workingPosition;
    @Column(name = "working_place")
    private Double workingPlace;

    @ManyToMany
    @JoinTable(
            name = "reacted_comments",
            joinColumns = @JoinColumn(name = "user_email"),
            inverseJoinColumns = @JoinColumn(name = "comment_id"))
    Set<User> reactedComments;

    @ManyToMany
    @JoinTable(
            name = "requests",
            joinColumns = @JoinColumn(name = "user_from"),
            inverseJoinColumns = @JoinColumn(name = "user_to"))
    Set<User> incomingRequests;

    @ManyToMany
    @JoinTable(
            name = "requests",
            joinColumns = @JoinColumn(name = "user_to"),
            inverseJoinColumns = @JoinColumn(name = "user_from"))
    Set<User> outgoingRequests;

    public User() {
    }

    public User(String email, String password, String name, String surname, String workingPosition, Double workingPlace) {
        this.email = email;
        this.password = password;
        this.name = name;
        this.surname = surname;
        this.workingPosition = workingPosition;
        this.workingPlace = workingPlace;
    }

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

    public Set<User> getReactedComments() {
        return reactedComments;
    }

    public void setReactedComments(Set<User> reactedComments) {
        this.reactedComments = reactedComments;
    }

    public Set<User> getIncomingRequests() {
        return incomingRequests;
    }

    public void setIncomingRequests(Set<User> incomingRequests) {
        this.incomingRequests = incomingRequests;
    }

    public Set<User> getOutgoingRequests() {
        return outgoingRequests;
    }

    public void setOutgoingRequests(Set<User> outgoingRequests) {
        this.outgoingRequests = outgoingRequests;
    }

    @Override
    public String toString() {
        return "User{" +
                "email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", workingPosition='" + workingPosition + '\'' +
                ", workingPlace=" + workingPlace +
                ", reactedComments=" + reactedComments +
                ", incomingRequests=" + incomingRequests +
                ", outgoingRequests=" + outgoingRequests +
                '}';
    }
}