package com.farmconnect.requests;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class ResourceRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String requestedBy;
    @NotBlank private String resource;
    @Min(1) private Integer quantity;
    @NotBlank private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRequestedBy() { return requestedBy; }
    public void setRequestedBy(String requestedBy) { this.requestedBy = requestedBy; }
    public String getResource() { return resource; }
    public void setResource(String resource) { this.resource = resource; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
