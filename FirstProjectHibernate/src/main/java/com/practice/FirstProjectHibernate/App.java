package com.practice.FirstProjectHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name, mark, phonee");
        Students st = new Students(sc.next(), sc.nextInt(), sc.next());
        Configuration con = new Configuration();
        con.configure("hibernate.cfg.xml");
        
        SessionFactory factory = con.buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction tran = session.beginTransaction();
       
        
        session.persist(st);
        
        tran.commit();
        
        session.close();
        factory.close();
        System.out.println("insert success");
        
        
    }
}
