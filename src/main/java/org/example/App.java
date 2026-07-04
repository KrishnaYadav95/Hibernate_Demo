package org.example;

import jakarta.annotation.Priority;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.example.student;

// implementaion of first level cache
public class App {
    public static void main(String[] args) {
        @Priority(1)
        student s1 = new student();
        s1.setId(101);
        s1.setName("Krishna");
        s1.setStudentClass("Bscs");
          @Priority(2)
        marks m= new marks();
        m.setCompMarks(12.4);
        m.setMathMarks(45.6);
        m.setEngMarks(34);
        s1.setStudent_marks(m);



        Configuration config= new Configuration();

        config.addAnnotatedClass(student.class);

        config.configure("hibernate.cfg.xml");

        SessionFactory factory = config.buildSessionFactory();
        Session session1 = factory.openSession();
        Transaction t= session1.beginTransaction();

         s1= session1.get(student.class , 101);
        System.out.println("Session1 fetch"+s1);

        student s2=session1.get(student.class , 101);
        System.out.println("session1 fetch again"+ s2);

//        session1.persist(s1);
        t.commit();
        session1.close();


    }
}