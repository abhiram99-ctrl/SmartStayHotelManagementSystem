package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.Loyalty;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class LoyaltyDAO {

    // SAVE LOYALTY
    public void saveLoyalty(
            Loyalty loyalty
    ) {

        Transaction transaction =
                null;

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            transaction =
                    session.beginTransaction();

            session.persist(
                    loyalty
            );

            transaction.commit();

            System.out.println(
                    "\nLoyalty Saved Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Saving Loyalty"
            );
        }
    }

    // UPDATE LOYALTY
    public void updateLoyalty(
            Loyalty loyalty
    ) {

        Transaction transaction =
                null;

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            transaction =
                    session.beginTransaction();

            session.merge(
                    loyalty
            );

            transaction.commit();

            System.out.println(
                    "\nLoyalty Updated Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Updating Loyalty"
            );
        }
    }
}