package com.example.skill2;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        Metadata md = new MetadataSources(ssr).getMetadataBuilder().build();

        SessionFactory sf = md.getSessionFactoryBuilder().build();
        Session s = sf.openSession();
        Transaction t = s.beginTransaction();
        
        // ================= INSERT =================
//        Product p1 = new Product("Laptop", "Dell i5", 55000, 10);
//        s.save(p1);
//
//        Product p2 = new Product("Mouse", "Wireless", 800, 50);
//        s.save(p2);

        // ================= UPDATE =================
//        Product p = s.get(Product.class, 1);
//        if (p != null) {
//            p.setPrice(52000);
//            p.setQuantity(8);
//            s.update(p);
//        }
////
//        // ================= DELETE =================
//        Product del = s.get(Product.class, 2);
//        if (del != null) {
//            s.delete(del);
//        }
//
//        // ================= DISPLAY =================
        List<Product> list = s.createQuery("from Product", Product.class).list();
        for (Product prod : list) {
            System.out.println(
                prod.getid() + " " +
                prod.getName() + " " +
                prod.getDescription() + " " +
                prod.getPrice() + " " +
                prod.getQuantity()
            );
//        
        
        t.commit();
        s.close();

    }

    }
}
