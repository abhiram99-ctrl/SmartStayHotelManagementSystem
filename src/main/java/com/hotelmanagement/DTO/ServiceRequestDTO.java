package com.hotelmanagement.DTO;

public class ServiceRequestDTO {

    private int requestId;

    private String customerName;

    private String requestType;

    private String status;

    // GETTERS

    public int getRequestId() {
        return requestId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getRequestType() {
        return requestType;
    }

    public String getStatus() {
        return status;
    }

    // SETTERS

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}