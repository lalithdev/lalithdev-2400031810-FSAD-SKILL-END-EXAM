package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class ClientDemo {
    public static void main(String[] args) {
        // Build SessionFactory
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();

        // Perform Operations
        insertCourse(sf);
        viewCourse(sf);

        sf.close();
    }

    private static void insertCourse(SessionFactory sf) {
        Session session = sf.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Course course = new Course();
            course.setName("Full Stack Development");
            course.setDescription("Comprehensive course on web development.");
            course.setDate("2026-05-02");
            course.setStatus("Active");

            session.persist(course); // Using persist as it's a persistent object operation
            transaction.commit();
            System.out.println("Course inserted successfully! ID: " + course.getId());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    private static void viewCourse(SessionFactory sf) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Course ID to view: ");
        int id = scanner.nextInt();

        Session session = sf.openSession();
        try {
            Course course = session.get(Course.class, id);
            if (course != null) {
                System.out.println("Course Details:");
                System.out.println(course);
            } else {
                System.out.println("Course with ID " + id + " not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
