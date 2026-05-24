package com.hotelmanagement.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    // GET SESSION FACTORY
    public static SessionFactory getSessionFactory() {

        if (sessionFactory == null) {

            try {

                sessionFactory =
                        new Configuration()
                                .configure(
                                        "hibernate.cfg.xml"
                                )
                                .buildSessionFactory();

            } catch (Exception e) {

                System.out.println(
                        "\nHibernate Initialization Failed"
                );

                e.printStackTrace();
            }
        }

        return sessionFactory;
    }

    // CLOSE SESSION FACTORY
    public static void shutdown() {

        if (sessionFactory != null) {

            sessionFactory.close();
        }
    }
}