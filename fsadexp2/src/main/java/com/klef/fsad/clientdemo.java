package com.klef.fsad;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // CREATE
        Student s1 = new Student(1, "Manisha", "CSE");
        session.save(s1);

        // READ
        Student s = session.get(Student.class, 1);
        System.out.println("Name: " + s.getName());

        // UPDATE
        s.setName("Mia");
        session.update(s);

        // DELETE
        session.delete(s);

        tx.commit();
        session.close();
    }
}