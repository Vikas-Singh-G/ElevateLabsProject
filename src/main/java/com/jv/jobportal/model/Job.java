package com.jv.jobportal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
public class Job {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length=4000)
    private String description;
    private String location;
    @ManyToOne
    @JoinColumn(name = "employer_id")
    private User employer;
    private LocalDateTime createdAt = LocalDateTime.now();
    private boolean open = true;

    public Job() {}
    public Job(String title, String description, String location, User employer) {
        this.title = title; this.description = description; this.location = location; this.employer = employer;
    }
    // getters/setters
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String t){this.title=t;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
    public String getLocation(){return location;} public void setLocation(String l){this.location=l;}
    public User getEmployer(){return employer;} public void setEmployer(User u){this.employer=u;}
    public boolean isOpen(){return open;} public void setOpen(boolean open){this.open=open;}
}
