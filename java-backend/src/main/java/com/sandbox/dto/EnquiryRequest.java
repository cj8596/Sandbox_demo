package com.sandbox.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EnquiryRequest {

    @NotBlank(message = "Please enter your full name.")
    @Size(max = 120, message = "Name must be 120 characters or fewer.")
    private String name;

    @NotBlank(message = "Please enter your phone number.")
    @Size(max = 25, message = "Phone number must be 25 characters or fewer.")
    private String phone;

    @NotBlank(message = "Please enter your email address.")
    @Email(message = "Please enter a valid email address.")
    @Size(max = 190, message = "Email must be 190 characters or fewer.")
    private String email;

    @NotBlank(message = "Please select a course.")
    @Size(max = 180, message = "Course must be 180 characters or fewer.")
    private String course;

    @NotBlank(message = "Please select a preferred campus.")
    @Size(max = 180, message = "Campus must be 180 characters or fewer.")
    private String campus;

    @Size(max = 3000, message = "Message must be 3000 characters or fewer.")
    private String message;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public String getCampus() { return campus; }
    public void setCampus(String campus) { this.campus = campus; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
