package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Supplier s = new Supplier();
        s.setName("ABC Supplier");
        s.setDescription("Electronics");
        s.setDate(new Date());
        s.setStatus("Active");

        session.save(s);
        System.out.println("Inserted Successfully");

        // UPDATE
        Supplier sup = session.get(Supplier.class, s.getId());
        sup.setName("Updated Supplier");
        sup.setStatus("Inactive");

        session.update(sup);
        System.out.println("Updated Successfully");

        tx.commit();
        session.close();
    }
}