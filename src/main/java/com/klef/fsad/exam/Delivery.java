package com.klef.fsad.exam;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="delivery")
public class Delivery{
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private int id;
 private String name;
 private String date;
 private String status;
 private String address;

 public Delivery(){}

 public Delivery(String name,String date,String status,String address)
 {
  this.name=name;
  this.date=date;
  this.status=status;
  this.address=address;
 }

 // getters and setters
}