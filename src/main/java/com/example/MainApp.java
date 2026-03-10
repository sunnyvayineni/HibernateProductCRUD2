package com.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.entity.Product;
import com.example.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // ================= INSERT =================

        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop","Gaming Laptop",75000,5);
        Product p2 = new Product("Mouse","Wireless Mouse",500,20);

        session.persist(p1);
        session.persist(p2);

        tx.commit();

        System.out.println("Products Inserted");


        // ================= READ =================

        Product product = session.get(Product.class,1);

        if(product != null){
            System.out.println("Product Name : " + product.getName());
        }else{
            System.out.println("Product not found");
        }


        // ================= UPDATE =================

        session.beginTransaction();

        if(product != null){
            product.setPrice(70000);
            session.merge(product);
            System.out.println("Product Updated");
        }

        session.getTransaction().commit();


        // ================= DELETE =================

        session.beginTransaction();

        Product deleteProduct = session.get(Product.class,2);

        if(deleteProduct != null){
            session.remove(deleteProduct);
            System.out.println("Product Deleted");
        }else{
            System.out.println("Product not found for deletion");
        }

        session.getTransaction().commit();


        session.close();
    }
}