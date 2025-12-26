package com.example.skill2;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Product {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
  String name;
  String description;
  double price;
  int quantity;
  
  
  public Product() {}

  public Product(String name, String description, double price, int quantity) {
      this.name = name;
      this.description = description;
      this.price = price;
      this.quantity = quantity;
  }
  
  
  public int getid() {
	return id;
  }
  public void setid(int productid) {
	id = productid;
  }
  public String getName() {
	return name;
  }
  public void setName(String name) {
	this.name = name;
  }
  public String getDescription() {
	return description;
  }
  public void setDescription(String description) {
	this.description = description;
  }
  public double getPrice() {
	return price;
  }
  public void setPrice(double price) {
	this.price = price;
  }
  public int getQuantity() {
	return quantity;
  }
  public void setQuantity(int quantity) {
	this.quantity = quantity;
  }
  
  
  
}
