package com.hotelmanagement.main;

import com.hotelmanagement.config.HibernateUtil;

public class TestHibernate {

    public static void main(String[] args) {

        HibernateUtil
                .getSessionFactory();

        System.out.println(
                "Hibernate Started Successfully"
        );
    }
}