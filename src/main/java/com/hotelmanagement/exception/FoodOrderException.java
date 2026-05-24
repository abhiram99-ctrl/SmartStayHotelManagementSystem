package com.hotelmanagement.exception;

public class FoodOrderException
        extends RuntimeException {

    public FoodOrderException(
            String message
    ) {

        super(
                message
        );
    }
}