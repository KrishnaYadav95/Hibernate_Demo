package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.example.student;


public class App {
    public static void main(String[] args) {
        student s1 = new student();
        s1.setId(103);
        s1.setName("brijesh");
        s1.setStudentClass("10 fail");
        // here using save(s1) is not enough
        // step->1   // so we have to provide database info in a xml file..
        // u can save the file name as hibernate.cfg.xml

        Configuration config= new Configuration();
        config.addAnnotatedClass(student.class);
        config.configure("hibernate.cfg.xml");
        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();
        Transaction t= session.beginTransaction();
        session.persist(s1);
        t.commit();
        System.out.println("Successfully Updated");
        factory.close();
        session.close();
    }
}