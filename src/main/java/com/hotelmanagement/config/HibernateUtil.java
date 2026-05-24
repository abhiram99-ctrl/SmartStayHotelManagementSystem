package com.hotelmanagement.config;

import com.hotelmanagement.entity.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {

        try {

            Configuration configuration =
                    new Configuration();

            configuration.configure(
                    "hibernate.cfg.xml"
            );

            // REGISTER ENTITY CLASSES
            configuration.addAnnotatedClass(User.class);
            configuration.addAnnotatedClass(Room.class);
            configuration.addAnnotatedClass(Booking.class);
            configuration.addAnnotatedClass(Payment.class);
            configuration.addAnnotatedClass(FoodItem.class);
            configuration.addAnnotatedClass(FoodOrder.class);
            configuration.addAnnotatedClass(Feedback.class);
            configuration.addAnnotatedClass(ServiceRequest.class);
            configuration.addAnnotatedClass(WaitingList.class);
            configuration.addAnnotatedClass(Loyalty.class);
            configuration.addAnnotatedClass(AuditLog.class);

            sessionFactory =
                    configuration.buildSessionFactory();

        } catch (Exception e) {

            System.out.println(
                    "\nHibernate Initialization Failed"
            );

            e.printStackTrace();
        }
    }

    // GET SESSION FACTORY
    public static SessionFactory getSessionFactory() {

        return sessionFactory;
    }
}