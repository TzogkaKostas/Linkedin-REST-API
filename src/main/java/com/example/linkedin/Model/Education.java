package com.example.linkedin.Model;

import javax.persistence.*;

@Entity
@Table(name = "education")
public class Education {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "education_id")
    private Integer educationId;
    private String school;
    private String degree;
    private String field;
    private String startDate;
    private String endDate;
    private boolean scope;

    @ManyToOne
    @JoinColumn(name = "user_email", referencedColumnName = "email")
    private User user;

    public Education() {
    }

    public Education(Integer educationId, String school, String degree, String field, String startDate, String endDate, boolean scope, User user) {
        this.educationId = educationId;
        this.school = school;
        this.degree = degree;
        this.field = field;
        this.startDate = startDate;
        this.endDate = endDate;
        this.scope = scope;
        this.user = user;
    }

    public Integer getEducationId() {
        return educationId;
    }

    public void setEducationId(Integer educationId) {
        this.educationId = educationId;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public boolean isScope() {
        return scope;
    }

    public void setScope(boolean publicFlag) {
        this.scope = publicFlag;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Education{" +
                "educationId=" + educationId +
                ", school='" + school + '\'' +
                ", degree='" + degree + '\'' +
                ", field='" + field + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", publicFlag=" + scope +
                ", user=" + user +
                '}';
    }
}