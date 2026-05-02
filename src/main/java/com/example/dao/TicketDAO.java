package com.example.dao;

import com.example.entity.Ticket;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class TicketDAO {

    // I. Insert using persistent object
    public void saveTicket(Ticket ticket) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.save(ticket);   // Persistent state

            tx.commit();

            System.out.println("Ticket inserted successfully!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}