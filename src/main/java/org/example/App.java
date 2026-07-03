package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.example.student;


public class App {
    public static void main(String[] args) {
        student s1 = new student();

        Configuration config= new Configuration();
        config.addAnnotatedClass(student.class);
        config.configure("hibernate.cfg.xml");
        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();
        Transaction t= session.beginTransaction();
         s1=session.get(student.class ,103);
        System.out.println(s1);
        t.commit();

        factory.close();
        session.close();
    }
}