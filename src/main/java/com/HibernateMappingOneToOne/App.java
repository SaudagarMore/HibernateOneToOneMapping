package com.HibernateMappingOneToOne;

import java.util.Scanner;

import org.hibernate.Session;

public class App 
{
    public static void main( String[] args )
    {
       Session  session=HibernateConfiguration.GetSessionFactory().openSession();
       Scanner sa=new Scanner(System.in);
       System.out.println("Enter Person Name:");
       String name=sa.next();
       System.out.println("Enter Person Contact:");
       String Contact=sa.next();
       PersonEntity personEntity=new PersonEntity(name, Contact);
       
       System.out.println("Enter Passport No:");
       long passportno=sa.nextLong();
       System.out.println("Enter Passport Validity:");
       String Validity=sa.next();
       PassPortEntity passPortEntity=new PassPortEntity(passportno, Validity, personEntity);
       
       session.save(personEntity);
       session.save(passPortEntity);
       session.beginTransaction().commit();

       session.close();
       System.out.println("Yes Person And Passport Created Succesfully in Sql");
    }
}