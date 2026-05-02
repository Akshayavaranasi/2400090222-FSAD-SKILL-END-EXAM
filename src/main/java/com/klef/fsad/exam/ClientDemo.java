package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {

    // Build SessionFactory from hibernate.cfg.xml
    private static SessionFactory buildSessionFactory() {
        return new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    }

    // ----------------------------------------------------------------
    // I. Insert records using a persistent object
    // ----------------------------------------------------------------
    public static void insertRecords(SessionFactory factory) {
        Session session = factory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            Ticket t1 = new Ticket(
                    "Login Issue",
                    new Date(),
                    "Open",
                    "User cannot login with correct credentials",
                    "High",
                    "Alice");

            Ticket t2 = new Ticket(
                    "Payment Failure",
                    new Date(),
                    "In Progress",
                    "Payment gateway returning timeout",
                    "Critical",
                    "Bob");

            Ticket t3 = new Ticket(
                    "UI Bug",
                    new Date(),
                    "Open",
                    "Button misaligned on mobile view",
                    "Low",
                    "Charlie");
            
            Ticket t4 = new Ticket(
            	    "Server Crash",
            	    new Date(),
            	    "Open",
            	    "Server crashes frequently",
            	    "Critical",
            	    "David"
            	);
            
            Ticket t5 = new Ticket(
            	    "Network Issue",
            	    new Date(),
            	    "Open",
            	    "Internet connectivity is unstable",
            	    "Medium",
            	    "Akshaya"
            	);
            
            Ticket t6 = new Ticket(
                    "Payment Failure",
                    new Date(),
                    "In Progress",
                    "Payment gateway returning timeout",
                    "Critical",
                    "Praveen");

            // Persist objects (INSERT via persistent object)
            session.save(t1);
            session.save(t2);
            session.save(t3);
            session.save(t4);
            session.save(t5);
            session.save(t6);

            tx.commit();
            System.out.println("=== Records Inserted Successfully ===");
            System.out.println("Inserted: " + t1);
            System.out.println("Inserted: " + t2);
            System.out.println("Inserted: " + t3);
            System.out.println("Inserted: " + t4);
            System.out.println("Inserted: " + t5);
            System.out.println("Inserted: " + t6);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ----------------------------------------------------------------
    // II. Update Name and Status by ID using HQL with positional parameters
    // ----------------------------------------------------------------
    public static void updateTicketByHQL(SessionFactory factory, int id,
                                         String newName, String newStatus) {
        Session session = factory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            // HQL UPDATE with positional parameters (?1, ?2, ?3)
            String hql = "UPDATE Ticket SET name = ?1, status = ?2 WHERE id = ?3";

            Query<?> query = session.createQuery(hql);
            query.setParameter(1, newName);
            query.setParameter(2, newStatus);
            query.setParameter(3, id);

            int rowsAffected = query.executeUpdate();
            tx.commit();

            System.out.println("\n=== HQL Update Executed (Positional Parameters) ===");
            System.out.println("HQL : " + hql);
            System.out.println("Rows affected : " + rowsAffected);
            System.out.println("Updated Ticket ID " + id
                    + " -> Name: " + newName + ", Status: " + newStatus);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ----------------------------------------------------------------
    // Helper – display all tickets using HQL SELECT
    // ----------------------------------------------------------------
    @SuppressWarnings("unchecked")
    public static void displayAllTickets(SessionFactory factory) {
        Session session = factory.openSession();
        try {
            String hql = "FROM Ticket";
            Query<Ticket> query = session.createQuery(hql, Ticket.class);
            List<Ticket> tickets = query.list();

            System.out.println("\n=== All Tickets in Database ===");
            if (tickets.isEmpty()) {
                System.out.println("No tickets found.");
            } else {
                for (Ticket t : tickets) {
                    System.out.println(t);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ----------------------------------------------------------------
    // Main
    // ----------------------------------------------------------------
    public static void main(String[] args) {
        SessionFactory factory = null;
        try {
            factory = buildSessionFactory();

            // I. Insert records using persistent objects
            insertRecords(factory);

            // Display all records after insert
            displayAllTickets(factory);

            // II. Update Name and Status for Ticket with ID = 1
            //     using HQL with positional parameters
            updateTicketByHQL(factory, 1, "Login Issue - Resolved", "Closed");

            // Display all records after update
            displayAllTickets(factory);

        } finally {
            if (factory != null) {
                factory.close();
            }
        }
    }
}
