package com.hotelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "service_requests")

public class ServiceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int requestId;

    private String customerName;

    private String requestType;

    private String status;

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}