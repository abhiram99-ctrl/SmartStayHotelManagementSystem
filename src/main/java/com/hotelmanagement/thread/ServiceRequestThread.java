package com.hotelmanagement.thread;

import com.hotelmanagement.entity.ServiceRequest;
import com.hotelmanagement.service.ServiceRequestService;

public class ServiceRequestThread extends Thread {

    private final ServiceRequest request;

    // CONSTRUCTOR
    public ServiceRequestThread(
            ServiceRequest request
    ) {

        this.request =
                request;
    }

    @Override
    public void run() {

        ServiceRequestService requestService =
                new ServiceRequestService();

        requestService.createRequest(
                request
        );

        System.out.println(
                "\nService Request Thread Executed"
        );
    }
}