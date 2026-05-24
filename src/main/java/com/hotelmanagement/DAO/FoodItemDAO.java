package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.FoodItem;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class FoodItemDAO {

    // SAVE FOOD ITEM
    public void saveFoodItem(
            FoodItem foodItem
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
                    foodItem
            );

            transaction.commit();

            System.out.println(
                    "\nFood Item Added Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Adding Food Item"
            );

            e.printStackTrace();
        }
    }

    // GET FOOD BY ID
    public FoodItem getFoodById(
            int foodId
    ) {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.get(
                    FoodItem.class,
                    foodId
            );

        } catch (Exception e) {

            System.out.println(
                    "\nFood Item Not Found"
            );

            return null;
        }
    }

    // GET ALL FOOD ITEMS
    public List<FoodItem> getAllFoodItems() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM FoodItem",
                    FoodItem.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Food Menu"
            );

            return null;
        }
    }

    // UPDATE FOOD ITEM
    public void updateFoodItem(
            FoodItem foodItem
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
                    foodItem
            );

            transaction.commit();

            System.out.println(
                    "\nFood Item Updated Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Updating Food Item"
            );

            e.printStackTrace();
        }
    }

    // DELETE FOOD ITEM
    public void deleteFoodItem(
            int foodItemId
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

            FoodItem foodItem =
                    session.get(
                            FoodItem.class,
                            foodItemId
                    );

            if (foodItem != null) {

                session.remove(
                        foodItem
                );

                System.out.println(
                        "\nFood Item Deleted Successfully"
                );
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Deleting Food Item"
            );

            e.printStackTrace();
        }
    }
}