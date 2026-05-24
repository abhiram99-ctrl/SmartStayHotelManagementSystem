package com.hotelmanagement.service;

import com.hotelmanagement.DAO.WaitingListDAO;
import com.hotelmanagement.entity.WaitingList;

import java.util.List;

public class WaitingListService {

    private final WaitingListDAO waitingListDAO =
            new WaitingListDAO();

    // ADD TO WAITING LIST
    public void addToWaitingList(
            WaitingList waitingList
    ) {

        waitingListDAO.saveWaiting(
                waitingList
        );

        System.out.println(
                "\nCustomer Added To Waiting List"
        );
    }

    // VIEW WAITING LIST
    public void viewWaitingList() {

        List<WaitingList> waitingLists =
                waitingListDAO.getAllWaiting();

        if (waitingLists == null
                || waitingLists.isEmpty()) {

            System.out.println(
                    "\nWaiting List Empty"
            );

            return;
        }

        System.out.println(
                "\n===== WAITING LIST ====="
        );

        for (WaitingList waiting : waitingLists) {

            System.out.println(
                    "\nWaiting ID : "
                            + waiting.getWaitingId()
            );

            System.out.println(
                    "Customer Name : "
                            + waiting.getCustomerName()
            );

            System.out.println(
                    "Phone : "
                            + waiting.getPhone()
            );

            System.out.println(
                    "Requested Room Type : "
                            + waiting.getRoomType()
            );
        }
    }
}