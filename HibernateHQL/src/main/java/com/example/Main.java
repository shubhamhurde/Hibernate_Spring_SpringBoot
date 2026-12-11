package com.example;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;x 

public class Main {

    public static void main(String[] args) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        try {

            Query<Employee> query =
                    session.createQuery("FROM Employee", Employee.class);

            List<Employee> list = query.getResultList();

            for (Employee e : list) {
                System.out.println(e);
            }

        } finally {
            session.close();
            HibernateUtil.getSessionFactory().close();
        }
    }
}