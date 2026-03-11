package com.klef.fsad.exam;

import javax.security.auth.login.Configuration;

import org.hibernate.SessionFactory;

public class HibernateUtil
{
 static SessionFactory sessionFactory;

 static
 {
  sessionFactory=new Configuration().configure().buildSessionFactory();
 }

 public static SessionFactory getSessionFactory()
 {
  return sessionFactory;
 }
}