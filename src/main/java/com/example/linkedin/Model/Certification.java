package com.example.linkedin.Model;

import javax.persistence.*;

@Entity
@Table(name = "certification")
public class Certification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "certification_id")
    private Integer certificationId;
    private String name;
    private String organization;
    private String issueDate;
    @Column(name = "expiration_date")
    private String expirationDate;
    private Boolean scope;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    private User user;

    public Certification() {
    }

    public Integer getCertificationId() {
        return certificationId;
    }

    public void setCertificationId(Integer licenseId) {
        this.certificationId = licenseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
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
        return "Certification{" +
                "certificationId=" + certificationId +
                ", name='" + name + '\'' +
                ", organization='" + organization + '\'' +
                ", issueDate='" + issueDate + '\'' +
                ", expirationDate='" + expirationDate + '\'' +
                ", scope=" + scope +
//                ", user=" + user +
                '}';
    }
}