package com.praphull.StudentManagement.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class StudentRequestDto {
    @NotBlank
    private String name;

    @Email
    private String email;

    @NotNull
    @Positive
    private Integer rollNo;

    @NotBlank
    private String subject;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
