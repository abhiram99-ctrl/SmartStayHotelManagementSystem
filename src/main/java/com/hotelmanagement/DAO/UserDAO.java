package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.User;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class UserDAO {

    // SAVE USER
    public void saveUser(
            User user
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
                    user
            );

            transaction.commit();

            System.out.println(
                    "\nUser Saved Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Saving User"
            );

            e.printStackTrace();
        }
    }

    // FIND USER BY EMAIL
    public User findUserByEmail(
            String email
    ) {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(

                            "FROM User WHERE email = :email",
                            User.class
                    )
                    .setParameter(
                            "email",
                            email
                    )
                    .uniqueResult();

        } catch (Exception e) {

            System.out.println(
                    "\nError Finding User"
            );

            e.printStackTrace();

            return null;
        }
    }

    // VIEW ALL USERS
    public List<User> getAllUsers() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM User",
                    User.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Users"
            );

            e.printStackTrace();

            return null;
        }
    }

    // UPDATE USER
    public void updateUser(
            User user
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
                    user
            );

            transaction.commit();

            System.out.println(
                    "\nUser Updated Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Updating User"
            );

            e.printStackTrace();
        }
    }

    // DELETE USER
    public void deleteUser(
            int userId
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

            User user =
                    session.get(
                            User.class,
                            userId
                    );

            if (user != null) {

                session.remove(
                        user
                );

                System.out.println(
                        "\nUser Deleted Successfully"
                );
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Deleting User"
            );

            e.printStackTrace();
        }
    }
}