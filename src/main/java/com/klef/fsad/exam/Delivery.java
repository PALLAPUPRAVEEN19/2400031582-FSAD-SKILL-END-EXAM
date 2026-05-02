package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "delivery")
public class Delivery 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String Name;
    private String Date;
    private String Status;
    private Double Price;

    public Delivery() {}

    public Delivery(String name, String date, String status, Double price) {
        Name = name;
        Date = date;
        Status = status;
        Price = price;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return Name; }
    public void setName(String name) { Name = name; }

    public String getDate() { return Date; }
    public void setDate(String date) { Date = date; }

    public String getStatus() { return Status; }
    public void setStatus(String status) { Status = status; }

    public Double getPrice() { return Price; }
    public void setPrice(Double price) { Price = price; }
}