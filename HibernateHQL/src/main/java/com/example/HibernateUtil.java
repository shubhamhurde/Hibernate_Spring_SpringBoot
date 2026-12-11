package com.example;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sf = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {

        Properties p = new Properties();

        // Database Configuration

        p.setProperty("hibernate.connection.driver_class",
                "com.mysql.cj.jdbc.Driver");

        p.setProperty("hibernate.connection.url",
                "jdbc:mysql://localhost:3306/jap91");

        p.setProperty("hibernate.connection.username", "root");

        p.setProperty("hibernate.connection.password",
                "usha@205");

        // Hibernate Properties

        p.setProperty("hibernate.dialect",
                "org.hibernate.dialect.MySQLDialect");

        p.setProperty("hibernate.hbm2ddl.auto", "update");

        p.setProperty("hibernate.show_sql", "true");

        p.setProperty("hibernate.format_sql", "true");

        // Configuration

        SessionFactory factory = new Configuration()
                .setProperties(p)
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory();

        return factory;
    }

    public static SessionFactory getSessionFactory() {
        return sf;
    }
}