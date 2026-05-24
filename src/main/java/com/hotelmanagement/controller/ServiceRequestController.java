package com.hotelmanagement.controller;

import com.hotelmanagement.entity.ServiceRequest;
import com.hotelmanagement.service.ServiceRequestService;

public class ServiceRequestController {

    private final ServiceRequestService requestService =
            new ServiceRequestService();

    // CREATE REQUEST
    public void createRequest(
            ServiceRequest request
    ) {

        requestService.createRequest(
                request
        );
    }

    // VIEW REQUESTS
    public void viewRequests() {

        requestService.viewRequests();
    }

    // UPDATE REQUEST STATUS
    public void updateStatus(
            int requestId,
            String status
    ) {

        requestService.updateRequestStatus(
                requestId,
                status
        );
    }

    // DELETE REQUEST
    public void deleteRequest(
            int requestId
    ) {

        requestService.deleteRequest(
                requestId
        );
    }
}