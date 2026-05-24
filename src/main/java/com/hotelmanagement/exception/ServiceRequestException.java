package com.hotelmanagement.exception;

public class ServiceRequestException
        extends RuntimeException {

    public ServiceRequestException(
            String message
    ) {

        super(
                message
        );
    }
}