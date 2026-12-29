package com.shubham.testtrack.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Bug {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String title;
    @Column(length = 2000) private String description;
    private String severity = "Medium";
    private String priority = "Medium";
    private String status = "Open";
    private String assignedTo;
    private String environment;

    public Long getId(){return id;}
    public String getTitle(){return title;}
    public void setTitle(String v){title=v;}
    public String getDescription(){return description;}
    public void setDescription(String v){description=v;}
    public String getSeverity(){return severity;}
    public void setSeverity(String v){severity=v;}
    public String getPriority(){return priority;}
    public void setPriority(String v){priority=v;}
    public String getStatus(){return status;}
    public void setStatus(String v){status=v;}
    public String getAssignedTo(){return assignedTo;}
    public void setAssignedTo(String v){assignedTo=v;}
    public String getEnvironment(){return environment;}
    public void setEnvironment(String v){environment=v;}
}
