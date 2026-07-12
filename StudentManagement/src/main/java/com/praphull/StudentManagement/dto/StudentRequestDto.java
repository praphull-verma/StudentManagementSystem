package com.praphull.StudentManagement.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class StudentRequestDto {
    @NotBlank(message = "Name cannot be blank")
    private String name;

    @Email(message = "Email format is not correct.")
    @NotBlank(message = "Email can not be blank.")
    private String email;

    @NotNull(message = "Roll Number cannot be null.")
    @Positive(message = "Roll Number must be positive.")
    private Integer rollNo;

    @NotBlank(message = "Subject cannot be blank.")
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
