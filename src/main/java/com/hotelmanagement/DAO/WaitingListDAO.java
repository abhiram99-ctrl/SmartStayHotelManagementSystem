package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.WaitingList;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class WaitingListDAO {

    // SAVE WAITING ENTRY
    public void saveWaiting(
            WaitingList waitingList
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
                    waitingList
            );

            transaction.commit();

            System.out.println(
                    "\nWaiting List Entry Saved"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Saving Waiting List"
            );
        }
    }

    // VIEW WAITING LIST
    public List<WaitingList> getAllWaiting() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM WaitingList",
                    WaitingList.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Waiting List"
            );

            return null;
        }
    }
}