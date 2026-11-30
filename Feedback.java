package com.farmconnect.feedback;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Feedback {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String submittedBy;
    @NotBlank private String message;
    @Min(1) private Integer rating;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSubmittedBy() { return submittedBy; }
    public void setSubmittedBy(String submittedBy) { this.submittedBy = submittedBy; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
}
