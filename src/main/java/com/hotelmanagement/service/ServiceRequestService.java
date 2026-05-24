package com.hotelmanagement.service;

import com.hotelmanagement.DAO.ServiceRequestDAO;
import com.hotelmanagement.entity.ServiceRequest;

import java.util.List;

public class ServiceRequestService {

    private final ServiceRequestDAO requestDAO =
            new ServiceRequestDAO();

    // CREATE SERVICE REQUEST
    public void createRequest(
            ServiceRequest request
    ) {

        // DEFAULT STATUS
        request.setStatus(
                "OPEN"
        );

        // SAVE REQUEST
        requestDAO.saveRequest(
                request
        );

        System.out.println(
                "\nRoom Service Request Submitted Successfully"
        );
    }

    // VIEW ALL SERVICE REQUESTS
    public void viewRequests() {

        List<ServiceRequest> requests =
                requestDAO.getAllRequests();

        // NO REQUESTS FOUND
        if (requests == null
                || requests.isEmpty()) {

            System.out.println(
                    "\nNo Service Requests Found"
            );

            return;
        }

        System.out.println(
                "\n===== SERVICE REQUEST LIST ====="
        );

        for (ServiceRequest request : requests) {

            System.out.println(
                    "\nRequest ID : "
                            + request.getRequestId()
            );

            System.out.println(
                    "Customer Name : "
                            + request.getCustomerName()
            );

            System.out.println(
                    "Request Type : "
                            + request.getRequestType()
            );

            System.out.println(
                    "Status : "
                            + request.getStatus()
            );
        }
    }

    // UPDATE REQUEST STATUS
    public void updateRequestStatus(
            int requestId,
            String status
    ) {

        // GET REQUEST
        ServiceRequest request =
                requestDAO.getRequestById(
                        requestId
                );

        // REQUEST NOT FOUND
        if (request == null) {

            System.out.println(
                    "\nService Request Not Found"
            );

            return;
        }

        // UPDATE STATUS
        request.setStatus(
                status
        );

        // SAVE UPDATE
        requestDAO.updateRequest(
                request
        );

        System.out.println(
                "\nService Request Status Updated Successfully"
        );
    }

    // DELETE REQUEST
    public void deleteRequest(
            int requestId
    ) {

        // GET REQUEST
        ServiceRequest request =
                requestDAO.getRequestById(
                        requestId
                );

        // REQUEST NOT FOUND
        if (request == null) {

            System.out.println(
                    "\nService Request Not Found"
            );

            return;
        }

        // DELETE REQUEST
        requestDAO.deleteRequest(
                requestId
        );

        System.out.println(
                "\nService Request Deleted Successfully"
        );
    }
}