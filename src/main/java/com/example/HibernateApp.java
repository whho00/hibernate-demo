package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateApp {
    public static void main(String[] args) {
        // Create SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(User.class)
                .buildSessionFactory();

        // Open Session
        Session session = factory.openSession();

        try {
            // INSERT
            session.beginTransaction();
            User user = new User();
            user.setName("George");
            user.setEmail("george@example.com");
            session.persist(user);
            session.getTransaction().commit();
            System.out.println("✅ User saved with ID: " + user.getId());

            // READ
            session = factory.openSession(); // reopen session
            session.beginTransaction();
            User u1 = session.get(User.class, user.getId());
            System.out.println("✅ User: " + (u1 != null ? u1.getName() : "null"));
            session.getTransaction().commit();

            // UPDATE
            session = factory.openSession();
            session.beginTransaction();
            u1.setName("Updated");
            session.merge(u1);
            session.getTransaction().commit();
            System.out.println("✅ User updated");

            // READ again
            session = factory.openSession();
            session.beginTransaction();
            User u2 = session.get(User.class, user.getId());
            System.out.println("✅ User2: " + (u2 != null ? u2.getName() : "null"));
            session.getTransaction().commit();

            // DELETE
            session = factory.openSession();
            session.beginTransaction();
            session.remove(u2);
            session.getTransaction().commit();
            System.out.println("✅ User deleted");

            // READ after delete
            session = factory.openSession();
            session.beginTransaction();
            User u3 = session.get(User.class, user.getId());
            System.out.println("✅ User3: " + (u3 != null ? u3.getName() : "null"));
            session.getTransaction().commit();

        } finally {
            factory.close();
        }
    }
}
