package com.hotelmanagement.controller;

import com.hotelmanagement.entity.WaitingList;
import com.hotelmanagement.service.WaitingListService;

public class WaitingListController {

    private final WaitingListService waitingListService =
            new WaitingListService();

    // ADD TO WAITING LIST
    public void addToWaitingList(
            WaitingList waitingList
    ) {

        waitingListService.addToWaitingList(
                waitingList
        );
    }

    // VIEW WAITING LIST
    public void viewWaitingList() {

        waitingListService.viewWaitingList();
    }
}