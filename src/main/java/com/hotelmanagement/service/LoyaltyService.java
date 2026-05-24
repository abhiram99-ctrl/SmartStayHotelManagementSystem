package com.hotelmanagement.service;

import com.hotelmanagement.DAO.LoyaltyDAO;
import com.hotelmanagement.entity.Loyalty;

public class LoyaltyService {

    private final LoyaltyDAO loyaltyDAO =
            new LoyaltyDAO();

    // SAVE LOYALTY
    public void saveLoyalty(
            Loyalty loyalty
    ) {

        loyaltyDAO.saveLoyalty(
                loyalty
        );

        System.out.println(
                "\nLoyalty Saved Successfully"
        );
    }

    // ADD POINTS
    public void addPoints(
            Loyalty loyalty,
            int points
    ) {

        loyalty.setPoints(
                loyalty.getPoints()
                        + points
        );

        loyaltyDAO.updateLoyalty(
                loyalty
        );

        System.out.println(
                "\nPoints Added Successfully"
        );
    }

    // REDEEM POINTS
    public void redeemPoints(
            Loyalty loyalty,
            int points
    ) {

        if (loyalty.getPoints() < points) {

            System.out.println(
                    "\nInsufficient Points"
            );

            return;
        }

        loyalty.setPoints(
                loyalty.getPoints()
                        - points
        );

        loyaltyDAO.updateLoyalty(
                loyalty
        );

        System.out.println(
                "\nPoints Redeemed Successfully"
        );
    }
}