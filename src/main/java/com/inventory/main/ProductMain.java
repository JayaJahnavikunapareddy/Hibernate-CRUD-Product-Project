package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductMain {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Product p1 = new Product("Laptop","Gaming Laptop",75000,10);
        Product p2 = new Product("Mouse","Wireless Mouse",500,50);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        // RETRIEVE
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Product product = session2.get(Product.class,1);
        System.out.println(product.getName()+" "+product.getPrice());

        // UPDATE
        Transaction tx2 = session2.beginTransaction();
        product.setPrice(72000);
        session2.update(product);
        tx2.commit();

        // DELETE
        Transaction tx3 = session2.beginTransaction();
        session2.delete(product);
        tx3.commit();

        session2.close();

        System.out.println("CRUD Operations Completed");
    }
}