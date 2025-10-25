package com.jv.jobportal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class Application {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne @JoinColumn(name = "job_id")
    private Job job;
    @ManyToOne @JoinColumn(name = "applicant_id")
    private User applicant;
    @Column(length=2000)
    private String coverLetter;
    private LocalDateTime appliedAt = LocalDateTime.now();
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status = ApplicationStatus.APPLIED;

    public Application() {}
    public Application(Job job, User applicant, String coverLetter) {
        this.job = job; this.applicant = applicant; this.coverLetter = coverLetter;
    }
    // getters/setters
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Job getJob(){return job;} public void setJob(Job j){this.job=j;}
    public User getApplicant(){return applicant;} public void setApplicant(User u){this.applicant=u;}
    public String getCoverLetter(){return coverLetter;} public void setCoverLetter(String c){this.coverLetter=c;}
    public ApplicationStatus getStatus(){return status;} public void setStatus(ApplicationStatus s){this.status=s;}
}
