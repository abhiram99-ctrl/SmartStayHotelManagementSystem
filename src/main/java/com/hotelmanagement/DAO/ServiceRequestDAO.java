package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.ServiceRequest;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ServiceRequestDAO {

    // SAVE SERVICE REQUEST
    public void saveRequest(
            ServiceRequest request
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
                    request
            );

            transaction.commit();

            System.out.println(
                    "\nService Request Saved Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Saving Service Request"
            );

            e.printStackTrace();
        }
    }

    // VIEW ALL REQUESTS
    public List<ServiceRequest> getAllRequests() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM ServiceRequest",
                    ServiceRequest.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Service Requests"
            );

            e.printStackTrace();

            return null;
        }
    }

    // GET REQUEST BY ID
    public ServiceRequest getRequestById(
            int requestId
    ) {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.get(
                    ServiceRequest.class,
                    requestId
            );

        } catch (Exception e) {

            System.out.println(
                    "\nService Request Not Found"
            );

            return null;
        }
    }

    // UPDATE REQUEST
    public void updateRequest(
            ServiceRequest request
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
                    request
            );

            transaction.commit();

            System.out.println(
                    "\nService Request Updated Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Updating Service Request"
            );

            e.printStackTrace();
        }
    }

    // DELETE REQUEST
    public void deleteRequest(
            int requestId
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

            ServiceRequest request =
                    session.get(
                            ServiceRequest.class,
                            requestId
                    );

            if (request != null) {

                session.remove(
                        request
                );

                System.out.println(
                        "\nService Request Deleted Successfully"
                );
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Deleting Service Request"
            );

            e.printStackTrace();
        }
    }
}