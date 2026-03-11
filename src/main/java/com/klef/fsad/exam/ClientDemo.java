package com.klef.fsad.exam;

import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.Expression;

public class ClientDemo
{
 public static void main(String[] args)
 {
  Expression session=HibernateUtil.getSessionFactory().openSession();

  EntityTransaction tx=session.beginTransaction();

  Delivery d=new Delivery("Amazon","2026-03-11","Shipped","Hyderabad");

  session.save(d);

  tx.commit();

  System.out.println("Record Inserted");

  session.beginTransaction();

  String hql="delete from Delivery where id=?1";

  Query q=session.createQuery(hql);
  q.setParameter(1,1);

  int result=q.executeUpdate();

  session.getTransaction().commit();

  System.out.println(result+" Record Deleted");

  session.close();
 }
}