package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.FoodOrder;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class FoodOrderDAO {

    // SAVE FOOD ORDER
    public void saveFoodOrder(
            FoodOrder foodOrder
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
                    foodOrder
            );

            transaction.commit();

            System.out.println(
                    "\nFood Order Saved Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Saving Food Order"
            );
        }
    }

    // GET FOOD ORDER BY ID
    public FoodOrder getFoodOrderById(
            int foodOrderId
    ) {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.get(
                    FoodOrder.class,
                    foodOrderId
            );

        } catch (Exception e) {

            System.out.println(
                    "\nFood Order Not Found"
            );

            return null;
        }
    }

    // VIEW ALL FOOD ORDERS
    public List<FoodOrder> getAllFoodOrders() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM FoodOrder",
                    FoodOrder.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Food Orders"
            );

            return null;
        }
    }

    // UPDATE FOOD ORDER
    public void updateFoodOrder(
            FoodOrder foodOrder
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
                    foodOrder
            );

            transaction.commit();

            System.out.println(
                    "\nFood Order Updated Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Updating Food Order"
            );
        }
    }

    // DELETE FOOD ORDER
    public void deleteFoodOrder(
            int foodOrderId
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

            FoodOrder foodOrder =
                    session.get(
                            FoodOrder.class,
                            foodOrderId
                    );

            if (foodOrder != null) {

                session.remove(
                        foodOrder
                );

                System.out.println(
                        "\nFood Order Deleted Successfully"
                );
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Deleting Food Order"
            );
        }
    }
}