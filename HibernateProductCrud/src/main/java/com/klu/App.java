package com.klu;
import org.hibernate.Session;

import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

    	 Session session = HibernateUtil.getSessionFactory().openSession();
         Transaction tx = session.beginTransaction();

         Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
         Product p2 = new Product("Mouse", "Wireless Mouse", 800, 50);
         Product p3 = new Product("Keyboard", "Mechanical Keyboard", 2500, 30);

         session.save(p1);
         session.save(p2);
         session.save(p3);

         tx.commit();
         session.close();
         

         System.out.println("Products Inserted");
         
         
         session = HibernateUtil.getSessionFactory().openSession();
         Product product = session.get(Product.class, p1.getId());
         System.out.println("Retrieved Product: " + product.getName());
         session.close();

         // 3️⃣ UPDATE
         session = HibernateUtil.getSessionFactory().openSession();
         tx = session.beginTransaction();

         Product updateProduct = session.get(Product.class, p1.getId());
         updateProduct.setPrice(72000);
         updateProduct.setQuantity(8);

         tx.commit();
         session.close();

         System.out.println("Product Updated");
         session = HibernateUtil.getSessionFactory().openSession();
         tx = session.beginTransaction();

         Product deleteProduct = session.get(Product.class, p1.getId());
         session.delete(deleteProduct);

         tx.commit();
         session.close();

         System.out.println("Product Deleted");

         HibernateUtil.getSessionFactory().close();
         
         
         
    }
}
