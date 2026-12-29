package com.shubham.testtrack.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class TestCase {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String title;
    private String moduleName;
    @Column(length = 2000) private String steps;
    @Column(length = 1000) private String expectedResult;
    private String priority = "Medium";
    private String status = "Not Run";

    public Long getId(){return id;}
    public String getTitle(){return title;}
    public void setTitle(String v){title=v;}
    public String getModuleName(){return moduleName;}
    public void setModuleName(String v){moduleName=v;}
    public String getSteps(){return steps;}
    public void setSteps(String v){steps=v;}
    public String getExpectedResult(){return expectedResult;}
    public void setExpectedResult(String v){expectedResult=v;}
    public String getPriority(){return priority;}
    public void setPriority(String v){priority=v;}
    public String getStatus(){return status;}
    public void setStatus(String v){status=v;}
}
