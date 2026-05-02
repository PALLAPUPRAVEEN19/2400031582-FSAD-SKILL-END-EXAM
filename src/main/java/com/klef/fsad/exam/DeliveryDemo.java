package com.klef.fsad.exam;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class DeliveryDemo 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        // Load configuration
        Configuration cfg = new Configuration().configure();
        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // ✅ Take input from user
        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Date: ");
        String date = sc.next();

        System.out.print("Enter Status: ");
        String status = sc.next();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        // ✅ Insert
        Delivery d = new Delivery(name, date, status, price);
        session.save(d);

        tx.commit();
        session.close();

        System.out.println("Inserted Successfully with ID: " + d.getId());

        // ✅ Delete using positional parameter
        session = sf.openSession();
        tx = session.beginTransaction();

        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        Query<?> q = session.createQuery("delete from Delivery where id=?1");
        q.setParameter(1, id);
        q.executeUpdate();

        tx.commit();

        session.close();
        sf.close();
        sc.close();

        System.out.println("Deleted Successfully");
    }
}