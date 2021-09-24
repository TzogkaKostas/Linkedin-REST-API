package com.example.linkedin.Model;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;
    private String username;
    private String password;
    private String name;
    private String surname;
    @Column(name = "phone_number")
    private String phoneNumber;
    @Column(name = "working_position")
    private String workingPosition;
    @Column(name = "working_place")
    private String workingPlace;

    @OneToOne
    @JoinColumn(name = "image_id")
    private Multimedia multimedia;

    @ManyToMany
    @JoinTable(
            name = "reacted_posts",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "post_id"))
    Set<Post> reactedPosts;

    @ManyToMany
    @JoinTable(
            name = "requests",
            joinColumns = @JoinColumn(name = "user_to"),
            inverseJoinColumns = @JoinColumn(name = "user_from"))
    Set<User> incomingRequests;

    @ManyToMany
    @JoinTable(
            name = "requests",
            joinColumns = @JoinColumn(name = "user_from"),
            inverseJoinColumns = @JoinColumn(name = "user_to"))
    Set<User> outgoingRequests;

    @ManyToMany
    @JoinTable(
            name = "connections",
            joinColumns = @JoinColumn(name = "user_a"),
            inverseJoinColumns = @JoinColumn(name = "user_b"))
    Set<User> connections;

    @ManyToMany
    @JoinTable(
            name = "applications",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "job_id"))
    Set<Job> applications;

    @OneToMany(mappedBy="user")
    private Set<Experience> certifications;

    @OneToMany(mappedBy="user")
    private Set<Education> education;

    @OneToMany(mappedBy="user")
    private Set<Experience> experiences;

    public Multimedia getMultimedia() {
        return multimedia;
    }

    public void setMultimedia(Multimedia multimedia) {
        this.multimedia = multimedia;
    }

    public Set<Experience> getCertifications() {
        return certifications;
    }

    public void setCertifications(Set<Experience> certifications) {
        this.certifications = certifications;
    }

    public Set<Education> getEducation() {
        return education;
    }

    public void setEducation(Set<Education> education) {
        this.education = education;
    }

    public Set<Experience> getExperiences() {
        return experiences;
    }

    public void setExperiences(Set<Experience> experiences) {
        this.experiences = experiences;
    }

    public Set<User> getConnections() {
        return connections;
    }

    public void setConnections(Set<User> connections) {
        this.connections = connections;
    }

    public Set<Job> getApplications() {
        return applications;
    }

    public void setApplications(Set<Job> jobApplications) {
        this.applications = jobApplications;
    }

    public void insertApplication(Job job) {
        this.applications.add(job);
    }

    public User() {
    }

    public User(Integer userId, String username, String password, String name, String surname, String phoneNumber, String workingPosition, String workingPlace, Set<Post> reactedPosts, Set<User> incomingRequests, Set<User> outgoingRequests, Set<Experience> certifications, Set<Education> education, Set<Experience> experiences) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.name = name;
        this.surname = surname;
        this.phoneNumber = phoneNumber;
        this.workingPosition = workingPosition;
        this.workingPlace = workingPlace;
        this.reactedPosts = reactedPosts;
        this.incomingRequests = incomingRequests;
        this.outgoingRequests = outgoingRequests;
        this.certifications = certifications;
        this.education = education;
        this.experiences = experiences;
    }

    public User(Integer userId, String username, String password, String name, String surname, String workingPosition, String workingPlace, Set<Post> reactedPosts, Set<User> incomingRequests, Set<User> outgoingRequests) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.name = name;
        this.surname = surname;
        this.workingPosition = workingPosition;
        this.workingPlace = workingPlace;
        this.reactedPosts = reactedPosts;
        this.incomingRequests = incomingRequests;
        this.outgoingRequests = outgoingRequests;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String email) {
        this.username = email;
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

    public String getWorkingPlace() {
        return workingPlace;
    }

    public void setWorkingPlace(String workingPlace) {
        this.workingPlace = workingPlace;
    }

    public Set<Post> getReactedPosts() {
        return reactedPosts;
    }

    public void setReactedPosts(Set<Post> reactedComments) {
        this.reactedPosts = reactedComments;
    }

    public Set<User> getIncomingRequests() {
        return incomingRequests;
    }

    public void setIncomingRequests(Set<User> incomingRequests) {
        this.incomingRequests = incomingRequests;
    }

    public void insertIncomingRequest(User userFrom) {
        this.incomingRequests.add(userFrom);
    }
    public Set<User> getOutgoingRequests() {
        return outgoingRequests;
    }

    public void setOutgoingRequests(Set<User> outgoingRequests) {
        this.outgoingRequests = outgoingRequests;
    }

    public void insertOutgoingRequest(User userTo) {
        this.outgoingRequests.add(userTo);
    }

    public void deleteOutgoingRequest(User userTo) {
        this.outgoingRequests.remove(userTo);
    }

    public void deleteIncomingRequest(User userTo) {
        this.outgoingRequests.remove(userTo);
    }

    public void insertConnection(User user) {
        this.connections.add(user);
    }

    public void deleteConnection(User userTo) {
        this.connections.remove(userTo);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", workingPosition='" + workingPosition + '\'' +
                ", workingPlace=" + workingPlace +
                ", multimedia=" + multimedia +
                ", reactedPosts=" + reactedPosts +
                ", incomingRequests=" + incomingRequests +
                ", outgoingRequests=" + outgoingRequests +
                ", connections=" + connections +
                ", applications=" + applications +
                ", certifications=" + certifications +
                ", education=" + education +
                ", experiences=" + experiences +
                '}';
    }
}